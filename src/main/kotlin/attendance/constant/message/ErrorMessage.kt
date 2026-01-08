package attendance.constant.message

enum class ErrorMessage(val text: String) {
    INVALID_FORMAT("잘못된 형식을 입력하였습니다."),
    IS_HOLIDAY("%s은 등교일이 아닙니다."),
    NO_NICKNAME("등록되지 않은 닉네임입니다."),
    ALREADY_CHECK("이미 출석을 확인하였습니다. 필요한 경우 수정 기능을 이용해 주세요.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}