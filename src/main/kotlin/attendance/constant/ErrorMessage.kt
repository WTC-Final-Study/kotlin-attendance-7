package attendance.constant

enum class ErrorMessage(val text: String) {
    INVALID_FORMAT("잘못된 형식을 입력하셨습니다."),
    INVALID_NICKNAME("등록되지 않은 닉네임입니다."),
    ALREADY_ATTENDANCE("이미 출석을 확인하였습니다. 필요한 경우 수정 기능을 이용해주세요."),
    DAY_IS_FUTURE("아직 수정할 수 없습니다."),
    DAY_IS_HOLIDAY("은 등교일이 아닙니다."),
    CLOSE_TIME("캠퍼스 운영 시간에만 출석이 가능합니다.");

    override fun toString(): String = "[ERROR] $text"
    fun printDate(date: String): String = "[ERROR] ${date}요일은 등교일이 아닙니다."
}