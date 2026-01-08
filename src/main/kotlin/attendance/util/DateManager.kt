package attendance.util

import java.time.LocalDate
import java.time.LocalDateTime

object DateManager {

    fun now(): LocalDateTime {
        val now = LocalDateTime.now()
        val date = LocalDate.of(2024, 12, now.dayOfMonth)
        return LocalDateTime.of(date,now.toLocalTime())
    }
}