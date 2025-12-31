package attendance.constant

enum class OutputMessage(val text: String) {
    ATTENDANCE_RECORD("이번 달 %s의 출석 기록입니다.\n"),
    OUT("제적 대상자입니다."),
    TALK("면담 대상자입니다."),
    WARN("경고 대상자입니다."),
    WARNING_LIST("제적 위험자 조회 결과");

    override fun toString(): String {
        return text
    }
}