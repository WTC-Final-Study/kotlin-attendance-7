package attendance.controller

import attendance.common.ErrorType
import java.time.LocalTime

object InputParser {

    fun parseMenuChoice(input: String): Menu {
        require(input.isNotBlank()) { ErrorType.INVALID_FORMAT }

        val menu = requireNotNull(Menu.from(input.trim())) { ErrorType.INVALID_FORMAT }
        return menu
    }

    fun parseName(input: String): String {
        require(input.isNotBlank()) { ErrorType.INVALID_FORMAT }
        return input.trim()
    }

    fun parseTime(input: String): LocalTime {
        val parts = input.split(":").map { it.toIntOrNull() }
        require(parts.size == 2 && parts.all { it != null }) { ErrorType.INVALID_FORMAT }

        val (hour, minute) = parts.map { it!! }
        require(hour in 0..23 && minute in 0..59) { ErrorType.INVALID_FORMAT }

        return LocalTime.of(hour, minute)
    }
}
