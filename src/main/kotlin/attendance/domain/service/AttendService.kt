package attendance.domain.service

import attendance.domain.model.attend.AttendUnit
import attendance.domain.model.attend.AttendanceBook
import attendance.domain.model.attend.CrewAttendance
import attendance.domain.model.attend.EditResult
import attendance.domain.model.attend.Record
import attendance.domain.model.rules.CampusSchedule
import java.time.LocalDate
import java.time.LocalTime

class AttendService(
    private val attendanceBook: AttendanceBook
) {
    private val startDate = LocalDate.of(2024, 12, 1)

    fun addAttendance(name: String, date: LocalDate, time: LocalTime): AttendUnit {
        attendanceBook.addAttendance(name, date, time)
        return AttendUnit(date, time)
    }

    fun editAttendance(name: String, date: LocalDate, time: LocalTime): EditResult {
        val before = attendanceBook.getRecord(name, date)?.time
        attendanceBook.editAttendance(name, date, time)

        return EditResult(
            date = date,
            before = before,
            after = time
        )
    }

    fun checkCrewRecord(name: String, now: LocalDate): CrewAttendance {
        val records = attendanceBook.getCrewRecords(name)
        val result = getAttendUnits(records, now)

        return CrewAttendance(
            name, result
        )
    }

    private fun getAttendUnits(records: List<Record>, now: LocalDate): List<AttendUnit> {
        val cur = startDate
        val result: MutableList<AttendUnit> = mutableListOf()

        while (cur.isBefore(now)) {
            val record = records.firstOrNull { it.date.isEqual(cur) }

            if (!CampusSchedule.isAttendableDate(cur)) {
                cur.plusDays(1)
                continue
            }
            result.add(AttendUnit(cur, record?.time))
            cur.plusDays(1)
        }
        return result
    }
}
