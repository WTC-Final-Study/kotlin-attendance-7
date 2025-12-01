package attendance.domain.service

import attendance.common.ErrorType
import attendance.data.AttendanceRepository
import attendance.domain.model.Attendance
import attendance.domain.model.AttendanceChange
import attendance.domain.model.AttendanceEntry
import attendance.domain.model.AttendanceRecords
import attendance.domain.model.CrewAttendance
import attendance.domain.model.PenaltyLevel
import attendance.domain.model.schedule.Holiday
import attendance.domain.model.schedule.WTCSchedule
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

class AttendanceService(
    private val attendanceRepository: AttendanceRepository = AttendanceRepository()
) {
    private val records: AttendanceRecords =
        AttendanceRecords.Companion.from(attendanceRepository.getAttendances())

    fun validateAttendableDate(date: LocalDate) {
        require(isAttendableDate(date)) { ErrorType.NOT_SCHOOL_DAY.format(date) }
    }

    fun validateAttendableTime(date: LocalDate, time: LocalTime) {
        require(WTCSchedule.Companion.isOnCampusTime(date, time)) { ErrorType.NOT_CAMPUS_TIME }
    }

    private fun isAttendableDate(date: LocalDate): Boolean {
        val dayOfWeek = date.dayOfWeek
        return !Holiday.Companion.isOnHoliday(date) && dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY
    }

    fun validateAttendableCrew(name: String, date: LocalDate) {
        validateName(name)
        require(!records.isAlreadyAttended(name, date)) { ErrorType.ALREADY_ATTENDED }
    }

    fun validateName(name: String) {
        require(records.existsName(name)) { ErrorType.NON_EXISTS_NAME }
    }

    fun addAttendance(name: String, date: LocalDate, time: LocalTime): Attendance {
        val new = Attendance(
            name = name,
            entry = AttendanceEntry(
                date = date,
                time = time
            )
        )
        records.addAttendance(new)
        return new
    }

    fun validateEditDate(today: LocalDate, date: LocalDate) {
        require(!date.isAfter(today)) { ErrorType.CANNOT_EDIT_FUTURE }
        require(isAttendableDate(date)) { ErrorType.NOT_CAMPUS_TIME }
    }

    fun editAttendance(name: String, date: LocalDate, time: LocalTime): AttendanceChange {
        val prev = getAttendance(name, date)
        val new = Attendance(
            name = name,
            entry = AttendanceEntry(
                date = date,
                time = time
            )
        )
        records.editAttendance(new)
        return AttendanceChange(
            before = prev.entry,
            after = new.entry
        )
    }

    fun getAttendance(name: String, date: LocalDate): Attendance {
        return records.findAttendanceByNameAndDate(name, date)
            ?: Attendance(
                name = name,
                entry = AttendanceEntry(
                    date = date
                )
            )
    }

    fun getAttendances(name: String, today: LocalDate): CrewAttendance {
        val entries = records.getAttendanceEntriesByName(name)
        val filledEntries = fillAttendances(today, entries)

        return CrewAttendance(name, filledEntries)
    }

    fun fillAttendances(today: LocalDate, entries: List<AttendanceEntry>): List<AttendanceEntry> {
        var cur = LocalDate.of(2024, 12, 1)
        val filledEntries = mutableListOf<AttendanceEntry>()
        while (cur.isBefore(today)) {
            if (!isAttendableDate(cur)) {
                cur = cur.plusDays(1)
                continue
            }
            val entry = entries.find { it.date.isEqual(cur) }
                ?: AttendanceEntry(date = cur)
            filledEntries.add(entry)
            cur = cur.plusDays(1)
        }
        return filledEntries
    }

    fun getPenaltyCrews(today: LocalDate): List<CrewAttendance> {
        val attendances = records.getAllAttendances()
        val crews = attendances.groupBy { it.name }.map { (name, list) ->
            val filledEntries = fillAttendances(today, list.map { it.entry })
            CrewAttendance(name, filledEntries)
        }

        return crews.filter { it.penaltyLevel != PenaltyLevel.NONE }
            .sortedWith(
                compareByDescending<CrewAttendance> { it.penaltyLevel.warningLevel }
                    .thenByDescending { it.lateCount + it.absenceCount }
                    .thenBy { it.name }
            )
    }
}
