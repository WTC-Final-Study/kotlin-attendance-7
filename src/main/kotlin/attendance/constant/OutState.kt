package attendance.constant

enum class OutState(val text: String) {
    WARN("(경고)"),
    TALK("(면담)"),
    OUT("(제적)");

    override fun toString(): String {
        return text
    }
}