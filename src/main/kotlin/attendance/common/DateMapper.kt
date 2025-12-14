package attendance.common

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

object DateMapper {
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    fun String.toLocalDate(): LocalDate {
        return LocalDate.parse(this, dateFormatter)
    }

    fun String.toLocalTime(): LocalTime {
        return LocalTime.parse(this, timeFormatter)
    }
}
