package attendance.constant

enum class InputMessage(val text: String) {
    INPUT_NICKNAME("닉네임을 입력해 주세요."),
    INPUT_TIME("등교 시간을 입력해 주세요.");

    override fun toString(): String {
        return text
    }
}