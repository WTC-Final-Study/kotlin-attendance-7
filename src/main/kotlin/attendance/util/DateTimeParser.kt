package attendance.util

import java.time.LocalDateTime

object DateTimeParser {

    fun mergeDateAndTime(time: String, date: LocalDateTime = DateManager.now()): LocalDateTime {
        val hour = time.split(":").first().toInt()
        val minute = time.split(":").last().toInt()
        val newDate = date.withHour(hour).withMinute(minute)
        return newDate
    }
}