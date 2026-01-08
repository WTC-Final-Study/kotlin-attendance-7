package attendance.util

import attendance.constant.message.ErrorMessage

object InputValidator {

    fun validateFeature(input: String) {
        val feature = input.toIntOrNull()
        if (feature == null) {
            require(input == "q" || input == "Q") { ErrorMessage.INVALID_FORMAT.toString() }
        } else {
            require(feature in 1..4) { ErrorMessage.INVALID_FORMAT.toString() }
        }
    }
}