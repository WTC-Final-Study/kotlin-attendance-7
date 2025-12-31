package attendance.service

import attendance.constant.ErrorMessage
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

object DateManager {

    fun getToday(): String {
        val todayMonth = LocalDate.now().month
        val todayDay = LocalDate.now().dayOfMonth
        val today = LocalDate.of(2024, todayMonth, todayDay)
        val formatter = DateTimeFormatter.ofPattern("MM월 dd일")
        val dayOfWeek = getDayOfWeekKR(today)
        val result = "${today.format(formatter)} $dayOfWeek"
        return result
    }

    fun checkAttendanceDay() {
        val todayMonth = LocalDate.now().month
        val todayDay = LocalDate.now().dayOfMonth
        val today = LocalDate.of(2024, todayMonth, todayDay)
        require(today.dayOfWeek.value in 1..5) { ErrorMessage.NOT_STUDY_TODAY.toString().format(getToday()) }
    }

    fun checkModifyDay(day: String) {
        val todayMonth = LocalDate.now().month
        val todayDay = day.toInt()
        val day = LocalDate.of(2024, todayMonth, todayDay)
        val formatter = DateTimeFormatter.ofPattern("MM월 dd일")
        val dayOfWeek = getDayOfWeekKR(day)
        val result = "${day.format(formatter)} $dayOfWeek"
        require(day.dayOfWeek.value in 1..5) { ErrorMessage.NOT_STUDY_TODAY.toString().format(result)}
        require(day <= LocalDate.now()) { ErrorMessage.NOT_FUTURE.toString() }
    }

    fun checkAttendanceTime(attendanceTime: String) {
        val formatter = DateTimeFormatter.ofPattern("HH:mm")
        val todayMonth = LocalDate.now().month
        val todayDay = LocalDate.now().dayOfMonth
        val today = LocalDate.of(2024, todayMonth, todayDay)
        val studyTime = getStudyTime(today.dayOfWeek)
        val attendance = LocalTime.parse(attendanceTime, formatter)
        val start = LocalTime.parse(studyTime.first, formatter)
        val end = LocalTime.parse(studyTime.second, formatter)
        require(attendance in start..end) { ErrorMessage.NOT_OPEN_TIME.toString() }
    }

    private fun getStudyTime(dayOfWeek: DayOfWeek): Pair<String, String> {
        if (dayOfWeek == DayOfWeek.MONDAY) {
            return Pair("13:00", "18:00")
        } else {
            return Pair("10:00", "18:00")
        }
    }

    private fun getDayOfWeekKR(date: LocalDate): String {
        val dayOfWeek = date.dayOfWeek
        return when(dayOfWeek) {
            DayOfWeek.SUNDAY -> "일요일"
            DayOfWeek.MONDAY -> "월요일"
            DayOfWeek.TUESDAY -> "화요일"
            DayOfWeek.WEDNESDAY -> "수요일"
            DayOfWeek.THURSDAY -> "목요일"
            DayOfWeek.FRIDAY -> "금요일"
            DayOfWeek.SATURDAY -> "토요일"
        }
    }
}