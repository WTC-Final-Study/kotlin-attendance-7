package attendance.constant.message

enum class ErrorMessage(val text: String) {
    INVALID_FORMAT("잘못된 형식을 입력하였습니다.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}