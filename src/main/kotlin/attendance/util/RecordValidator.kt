package attendance.util

import attendance.constant.message.ErrorMessage
import attendance.service.RecordManager

object RecordValidator {

    fun validateNickname(nickname: String) {
        val records = RecordManager.getAllRecords()
        require(records.count { it.name == nickname } > 0) { ErrorMessage.NO_NICKNAME.toString() }
    }

    fun validateNoCheck(nickname: String) {
        val records = RecordManager.getAllRecords()
        val day = DateManager.now().dayOfMonth
        val filter = records.filter { it.name == nickname && it.datetime.dayOfMonth == day }
        require(filter.isEmpty()) { ErrorMessage.ALREADY_CHECK.toString() }
    }

    fun validateExistRecord(nickname: String, day: String) {
        val records = RecordManager.getAllRecords()
        val filter = records.filter { it.name == nickname && it.datetime.dayOfMonth == day.toInt() }
        require(filter.isNotEmpty()) { ErrorMessage.RECORD_NO_EXIST.toString() }
    }
}