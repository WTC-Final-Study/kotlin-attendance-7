package attendance.validator

import attendance.constant.ErrorMessage

object InputValidator {

    fun validateFeature(feature: String) {
        require(feature.isNotBlank())
        if(feature != "Q") {
            require(feature.toIntOrNull() != null)
            require(feature.toInt() in 1..4)
        }
    }
}