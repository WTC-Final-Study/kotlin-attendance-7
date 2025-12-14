package attendance.util

import attendance.constant.ErrorMessage
import attendance.model.Attendances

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
}