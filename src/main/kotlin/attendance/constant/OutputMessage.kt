package attendance.constant

enum class OutputMessage(val text: String) {
    INPUT_NICKNAME("닉네임을 입력해 주세요.");

    override fun toString(): String {
        return text
    }
}