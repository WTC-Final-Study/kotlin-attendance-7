package attendance.controller

enum class Menu(val command: String) {
    ATTEND("1"),
    EDIT_ATTENDANCE("2"),
    CHECK_CREW_RECORD("3"),
    CHECK_PENALTY("4"),
    QUIT("Q");

    companion object {
        fun from(input: String): Menu? {
            return entries.find { it.command.equals(input, ignoreCase = true) }
        }
    }
}
