package attendance.domain.service

import attendance.common.contants.ErrorType
import attendance.domain.model.attend.AttendUnit
import attendance.domain.model.attend.AttendanceBook
import java.time.LocalDate
import java.time.LocalTime

class AttendService(
    private val attendanceBook: AttendanceBook
) {

    fun addAttendance(name: String, date: LocalDate, time: LocalTime): AttendUnit {
        attendanceBook.addAttendance(name, date, time)
        return AttendUnit(date, time)
    }
}
