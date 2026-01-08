package attendance.util

import attendance.constant.message.ErrorMessage
import java.time.DayOfWeek
import java.time.LocalDateTime

object InputValidator {

    fun validateFeature(input: String) {
        val feature = input.toIntOrNull()
        if (feature == null) {
            require(input == "q" || input == "Q") { ErrorMessage.INVALID_FORMAT.toString() }
        } else {
            require(feature in 1..4) { ErrorMessage.INVALID_FORMAT.toString() }
        }
    }

    fun validateTimeFormat(input: String, time: LocalDateTime) {
        require(input.contains(":")) { ErrorMessage.INVALID_FORMAT.toString() }
        val inputTime = input.split(":")
        require(inputTime.size == 2) { ErrorMessage.INVALID_FORMAT.toString() }
        val hour = inputTime.first().toIntOrNull()
        val minute = inputTime.last().toIntOrNull()
        require(hour != null && minute != null) { ErrorMessage.INVALID_FORMAT.toString() }
        require(hour in 0..23) { ErrorMessage.INVALID_FORMAT.toString() }
        require(minute in 0..59) { ErrorMessage.INVALID_FORMAT.toString() }
        checkOpenTime(input, time)
    }

    fun validateDayFormat(input: String) {
        require(input.toIntOrNull() != null) { ErrorMessage.INVALID_FORMAT.toString() }
        require(input.toInt() in 1..31) { ErrorMessage.INVALID_FORMAT.toString() }
    }

    fun checkOpenTime(input: String, time: LocalDateTime) {
        val dayOfWeek = time.dayOfWeek
        val rawInputTime = input.split(":")
        val startTime = if (dayOfWeek == DayOfWeek.MONDAY) time.withHour(13).withMinute(0)
        else time.withHour(10).withMinute(0)
        val endTime = time.withHour(18).withMinute(0)
        val inputTime = time.withHour(rawInputTime.first().toInt())
            .withMinute(rawInputTime.last().toInt())
        require(inputTime.isAfter(startTime)) { ErrorMessage.NO_OPEN_TIME.toString() }
        require(inputTime.isBefore(endTime)) { ErrorMessage.NO_OPEN_TIME.toString() }
    }
}