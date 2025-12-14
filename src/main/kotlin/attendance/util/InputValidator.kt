package attendance.util

import attendance.constant.ErrorMessage
import attendance.model.Attendances
import camp.nextstep.edu.missionutils.DateTimes
import java.time.LocalDate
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

    fun validateTime(nickname: String, time: String, attendances: Attendances) {
        try {
            val formatter = DateTimeFormatter.ofPattern("YYYY-MM-dd")
            val localTime = DateTimes.now().format(formatter)

            val userInfo = attendances.attendanceList[nickname]
            userInfo?.let { data ->
                data.forEach { timeData ->
                    require(timeData.first.toString() != localTime) { ErrorMessage.ALREADY_ATTENDANCE.toString() }
                }
            }
            val parseTime = LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"))
        } catch (e: DateTimeParseException) {
            throw IllegalArgumentException(ErrorMessage.INVALID_FORMAT.toString())
        }
    }
}
