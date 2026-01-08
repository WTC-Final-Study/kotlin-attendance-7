package attendance.constant

enum class Status(val text: String) {
    ATTENDANCE("(출석)"),
    LATE("(지각)"),
    NOSHOW("(결석)");

    override fun toString(): String {
        return text
    }
}