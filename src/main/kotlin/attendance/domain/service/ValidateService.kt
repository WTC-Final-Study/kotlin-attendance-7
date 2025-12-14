package attendance.domain.service

import attendance.common.contants.ErrorType
import attendance.domain.model.attend.AttendanceBook
import attendance.domain.model.rules.CampusSchedule
import java.time.LocalDate
import java.time.LocalTime

class ValidateService(
    private val attendanceBook: AttendanceBook
) {
    fun isAttendableDate(date: LocalDate) {
        require(CampusSchedule.isAttendableDate(date)) { ErrorType.NOT_ATTENDABLE_DATE.format(date) }
    }

    fun isAttendableCrew(name: String, date: LocalDate) {
        validateName(name)
        require(!attendanceBook.alreadyAttend(name, date)) { ErrorType.ALREADY_ATTEND.format(date) }
    }

    fun isAttendableTime(date: LocalDate, time: LocalTime) {
        require(CampusSchedule.isAttendableTime(date, time)) { ErrorType.NOT_ATTENDABLE_TIME }
    }

    fun validateName(name: String) {
        require(attendanceBook.existCrew(name)) { ErrorType.NOT_EXIST_NAME }
    }

    fun isEditableDate(now: LocalDate, date: LocalDate) {
        require(!date.isAfter(now)) { ErrorType.CANNOT_EDIT_FUTURE }
        isAttendableDate(date)
    }
}
