package attendance.common

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateMapper {
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
    private val dateUiFormatter = DateTimeFormatter.ofPattern("MM월 dd일 EEEE", Locale.KOREAN)

    fun String.toLocalDate(): LocalDate {
        return LocalDate.parse(this, dateFormatter)
    }

    fun String.toLocalTime(): LocalTime {
        return LocalTime.parse(this, timeFormatter)
    }

    fun LocalDate.toUiString(): String {
        return this.format(dateUiFormatter)
    }

    fun LocalTime?.toUiString(): String {
        return this?.format(timeFormatter) ?: "--:--"
    }
}
