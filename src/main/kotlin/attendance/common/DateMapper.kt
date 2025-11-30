package attendance.common

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object DateMapper {
    private val DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
    fun String.toDateTimes(): LocalDateTime {
        return LocalDateTime.parse(this, DATETIME_FORMATTER)
    }
}
