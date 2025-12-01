package attendance.controller

import attendance.common.ErrorType
import java.time.DateTimeException
import java.time.LocalDate
import java.time.LocalTime
import java.time.Month
import java.time.Year
import java.time.YearMonth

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
        return try {
            LocalTime.of(hour, minute)
        } catch (e: DateTimeException) {
            throw IllegalArgumentException(ErrorType.INVALID_FORMAT.toString(), e)
        }
    }

    fun parseDate(yearMonth: YearMonth, input: String): LocalDate {
        val date = requireNotNull(input.toIntOrNull()) { ErrorType.INVALID_FORMAT }

        return try {
            LocalDate.of(yearMonth.year, yearMonth.monthValue, date)
        } catch (e: DateTimeException) {
            throw IllegalArgumentException(ErrorType.INVALID_FORMAT.toString(), e)
        }
    }
}
