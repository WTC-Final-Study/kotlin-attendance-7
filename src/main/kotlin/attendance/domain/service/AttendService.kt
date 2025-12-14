package attendance.domain.service

import attendance.domain.model.attend.AttendUnit
import attendance.domain.model.attend.AttendanceBook
import attendance.domain.model.attend.EditResult
import attendance.domain.model.attend.Record
import java.time.LocalDate
import java.time.LocalTime

class AttendService(
    private val attendanceBook: AttendanceBook
) {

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
}
