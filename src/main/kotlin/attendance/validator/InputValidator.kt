package attendance.validator

import attendance.constant.ErrorMessage
import java.time.LocalTime
import java.time.format.DateTimeFormatter

object InputValidator {

    fun validateFeature(feature: String) {
        require(feature.isNotBlank())
        if(feature != "Q") {
            require(feature.toIntOrNull() != null)
            require(feature.toInt() in 1..4)
        }
    }

    fun timeFormatValidator(time: String) {
        try {
            val formatter = DateTimeFormatter.ofPattern("HH:mm")
            LocalTime.parse(time, formatter)
        } catch (e: Exception) {
            throw IllegalArgumentException(ErrorMessage.INVALID_FORMAT.toString(), e)
        }
    }

    fun validateDay(day: String) {
        require(day.toIntOrNull() != null) { ErrorMessage.INVALID_FORMAT.toString() }
        require(day.toInt() in 1..31) { ErrorMessage.INVALID_FORMAT.toString() }
    }
}