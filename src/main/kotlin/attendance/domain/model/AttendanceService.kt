package attendance.domain.model

import attendance.data.AttendanceRepository
import attendance.domain.model.schedule.Holiday
import attendance.domain.model.schedule.WTCSchedule
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

class AttendanceService(
    private val attendanceRepository: AttendanceRepository = AttendanceRepository()
) {
    private val records: AttendanceRecords =
        AttendanceRecords.from(attendanceRepository.getAttendances())

    fun validateAttendableDate(today: LocalDate, date: LocalDate) {
        require(isAttendableDate(date)) { "[ERROR] 은 등교일이 아닙니다." }
    }

    fun validateAttendableTime(date: LocalDate, time: LocalTime) {
        require(WTCSchedule.isOnCampusTime(date, time)) { "" }
    }

    private fun isAttendableDate(date: LocalDate): Boolean {
        val dayOfWeek = date.dayOfWeek
        return !Holiday.isOnHoliday(date) && dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY
    }

    fun validateAttendableCrew(name: String, date: LocalDate) {
        validateName(name)
        require(!records.isAlreadyAttended(name, date)) { "이미 출석함" }
    }

    fun validateName(name: String) {
        require(records.existsName(name)) { "" }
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
        require(!date.isAfter(today))
        require(isAttendableDate(date))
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

    fun getAttendancesOf(name: String, today: LocalDate): CrewAttendance {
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

        return crews.filter { it.penaltyLevel != null }
            .sortedWith(
                compareByDescending<CrewAttendance> { it.lateCount + it.absenceCount }
                    .thenBy { it.name }
            )
    }
}
