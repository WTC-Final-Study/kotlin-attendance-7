package attendance.constant

enum class OutputMessage(val text: String) {
    WARNING("경고 대상자입니다."),
    INTERVIEW("면담 대상자입니다."),
    WEEDING("제적 대상자입니다.");

    override fun toString(): String = text
}