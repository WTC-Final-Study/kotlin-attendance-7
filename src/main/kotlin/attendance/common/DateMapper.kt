package attendance.common

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

object DateMapper {

    private val DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
    private val DATETIME_UI_FORMATTER = DateTimeFormatter.ofPattern("MM월 dd일 e요일")
    private val TIME_UI_FORMATTER = DateTimeFormatter.ofPattern("HH:mm")

    fun String.toDateTimes(): LocalDateTime {
        return LocalDateTime.parse(this, DATETIME_FORMATTER)
    }

    fun LocalDate.toUiString(): String {
        return this.format(DATETIME_UI_FORMATTER)
    }

    fun LocalTime?.toUiString(): String {
        return this?.format(TIME_UI_FORMATTER) ?: "--:--"
    }
}
