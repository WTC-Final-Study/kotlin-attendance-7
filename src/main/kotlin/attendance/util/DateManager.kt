package attendance.util

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime

object DateManager {

    fun now(): LocalDateTime {
        val now = LocalDateTime.now()
        val date = LocalDate.of(2024, 12, now.dayOfMonth)
        return LocalDateTime.of(date,now.toLocalTime())
    }

    fun isHoliday(): Boolean {
        val today = DateManager.now().plusDays(1)
        if(today.dayOfWeek == DayOfWeek.SATURDAY || today.dayOfWeek == DayOfWeek.SUNDAY
            || today.dayOfMonth == 25) return true
        return false
    }
}