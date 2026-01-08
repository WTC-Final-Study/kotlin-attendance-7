package attendance.util

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime

object DateManager {

    fun now(): LocalDateTime {
        val now = LocalDateTime.now().plusDays(15)
        val date = LocalDate.of(2024, 12, now.dayOfMonth)
        return LocalDateTime.of(date,now.toLocalTime())
    }

    fun isHolidayToday(): Boolean {
        val today = now()
        if(today.dayOfWeek == DayOfWeek.SATURDAY || today.dayOfWeek == DayOfWeek.SUNDAY
            || today.dayOfMonth == 25) return true
        return false
    }

    fun isHoliday(day: Int): Boolean {
        val date = now().withDayOfMonth(day)
        if(date.dayOfWeek == DayOfWeek.SATURDAY || date.dayOfWeek == DayOfWeek.SUNDAY
            || date.dayOfMonth == 25) return true
        return false
    }
}