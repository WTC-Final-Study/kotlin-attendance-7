package attendance.util

import attendance.constant.ErrorMessage
import attendance.model.Attendances
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

object InputValidator {
    fun validateInputFunction(function: String) {
        if (function == "Q") return
        val functionNumber = function.toIntOrNull()
        require(functionNumber != null) { ErrorMessage.INVALID_FORMAT.toString() }
        require(functionNumber in 1..4) { ErrorMessage.INVALID_FORMAT.toString() }
    }

    fun validateNickname(nickname: String, attendances: Attendances) {
        val list = attendances.attendanceList
        require(list.containsKey(nickname)) { ErrorMessage.INVALID_NICKNAME.toString() }
    }

    fun validateTime(time: String) {
        try {
            val parseTime = LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"))
        } catch (e: DateTimeParseException) {
            throw IllegalArgumentException(ErrorMessage.INVALID_FORMAT.toString())
        }
    }
}
