package attendance.util

import attendance.constant.message.ErrorMessage
import attendance.model.Record
import attendance.service.RecordManager

object RecordValidator {

    fun validateNickname(nickname: String) {
        val records = RecordManager.getRecords()
        require(records.count { it.name == nickname } > 0) { ErrorMessage.NO_NICKNAME.toString() }
    }

    fun validateNoCheck(nickname: String) {
        val records = RecordManager.getRecords()
        val day = DateManager.now().dayOfMonth
        val filter = records.filter { it.name == nickname && it.datetime.dayOfMonth == day }
        require(filter.isEmpty()) { ErrorMessage.ALREADY_CHECK.toString() }
    }
}