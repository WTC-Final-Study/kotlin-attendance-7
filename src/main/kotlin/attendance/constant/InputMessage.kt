package attendance.constant

enum class InputMessage(val text: String) {
    INPUT_NICKNAME("닉네임을 입력해 주세요."),
    INPUT_TIME("등교 시간을 입력해 주세요."),
    INPUT_MODIFY_NICKNAME("출석을 수정하려는 크루의 닉네임을 입력해 주세요."),
    INPUT_MODIFY_DAY("수정하려는 날짜(일)를 입력해 주세요."),
    INPUT_MODIFY_TIME("언제로 변경하겠습니까?");

    override fun toString(): String {
        return text
    }
}