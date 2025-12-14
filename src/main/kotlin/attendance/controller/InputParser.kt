package attendance.controller

import attendance.common.contants.ErrorType
import java.time.LocalTime

object InputParser {

    private val TIME_REGEX = Regex("^\\d{1,2}:\\d{1,2}$")
    fun parseChoice(input: String): Menu {
        val cleaned = input.trim().lowercase()
        return when (cleaned) {
            "1" -> Menu.ATTEND
            "2" -> Menu.EDIT
            "3" -> Menu.CHECK_CREW_RECORD
            "4" -> Menu.CHECK_WARNING_CREW
            "q" -> Menu.EXIT
            else -> {
                throw IllegalArgumentException(ErrorType.INVALID_FORMAT.toString())
            }
        }
    }

    fun parseTime(input: String): LocalTime {
        require(input.isNotBlank()) { ErrorType.INVALID_FORMAT }
        val cleaned = input.replace(" ", "")
        require(cleaned.matches(TIME_REGEX)) { ErrorType.INVALID_FORMAT }

        val (h, m) = input.split(":").map { requireNotNull(it.toIntOrNull()) { ErrorType.INVALID_FORMAT } }
        require(h in 0..23 && m in 0..59) { ErrorType.INVALID_FORMAT }

        return LocalTime.of(h, m)
    }

}
