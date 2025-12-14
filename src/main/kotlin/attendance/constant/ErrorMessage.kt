package attendance.constant

enum class ErrorMessage(val text: String) {
    INVALID_FORMAT("잘못된 형식을 입력하셨습니다."),
    INVALID_NICKNAME("등록되지 않은 닉네임입니다."),
    ALREADY_ATTENDANCE("이미 출석을 확인하였습니다. 필요한 경우 수정 기능을 이용해주세요."),
    DAY_IS_FUTURE("아직 수정할 수 없습니다.");

    override fun toString(): String = "[ERROR] $text"
}