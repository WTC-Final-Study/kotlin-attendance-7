package attendance.common

import attendance.common.DateMapper.toUiString
import java.time.LocalDate

enum class ErrorType(val message: String) {
    INVALID_FORMAT("잘못된 형식을 입력하였습니다."),
    NON_EXISTS_NAME("등록되지 않은 닉네임입니다."),
    NOT_SCHOOL_DAY("%s은 등교일이 아닙니다."),
    CANNOT_EDIT_FUTURE("아직 수정할 수 없습니다."),

    NOT_CAMPUS_TIME("캠퍼스 운영 시간에만 출석이 가능합니다."),
    ALREADY_ATTENDED("이미 출석을 확인하였습니다. 필요한 경우 수정 기능을 이용해 주세요."),

    UNKNOWN("알 수 없는 오류입니다.");

    override fun toString(): String {
        return "[ERROR] $message"
    }

    fun format(date: LocalDate): String {
        val formattedDate = date.toUiString()
        return "[ERROR] ${message.format(formattedDate)}"
    }
}
