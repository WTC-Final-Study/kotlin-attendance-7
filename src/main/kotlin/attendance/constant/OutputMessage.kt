package attendance.constant

enum class OutputMessage(val text: String) {
    ATTENDANCE_RECORD("이번 달 %s의 출석 기록입니다.\n");

    override fun toString(): String {
        return text
    }
}