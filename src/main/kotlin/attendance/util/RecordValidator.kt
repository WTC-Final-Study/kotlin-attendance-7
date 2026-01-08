package attendance.util

import attendance.constant.message.ErrorMessage
import attendance.model.Record

object RecordValidator {

    fun validateNickname(nickname: String, records: List<Record>) {
        require(records.count{it.name == nickname} > 0) { ErrorMessage.NO_NICKNAME.toString() }
    }
}