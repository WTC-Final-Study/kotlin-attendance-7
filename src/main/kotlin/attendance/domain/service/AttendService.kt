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
            before = AttendUnit(date, before),
            after = AttendUnit(date, time)
        )
    }

    fun checkCrewRecord(name: String, now: LocalDate): CrewAttendance {
        val units = attendanceBook.getCrewAttendUnits(name, startDate, now)

        return CrewAttendance(
            name, units
        )
    }

    fun checkWarningCrews(now: LocalDate): List<CrewAttendance> {
        val result = attendanceBook.getWarningCrew(now)

        return result.sortedWith(
            compareBy(
                { it.warningStatus.priority },
                { -(it.lateCount + it.absenceCount) },
                { it.name }
            )
        )
    }
}
