package attendance.constant.message

enum class OutputMessage(val text: String) {
    WELCOME("오늘은 %s입니다. 기능을 선택해 주세요.");

    override fun toString(): String {
        return text
    }
}