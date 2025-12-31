package attendance.service

import attendance.constant.ErrorMessage
import java.time.DayOfWeek
import java.time.LocalDate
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