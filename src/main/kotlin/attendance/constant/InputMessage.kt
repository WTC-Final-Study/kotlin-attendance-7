package attendance.constant

enum class InputMessage(val text: String) {
    GREETING("오늘은 %s입니다. 기능을 선택해 주세요."),
    VALUE("1. 출석 확인\n2. 출석 수정\n3. 크루별 출석 기록 확인\n4. 제적 위험자 확인\nQ. 종료"),
    NICKNAME("닉네임을 입력해 주세요."),
    ATTENDANCE_TIME("등교 시간을 입력해 주세요."),
    MODIFY_NICKNAME("출석을 수정하려는 크루의 닉네임을 입력해 주세요."),
    MODIFY_DAY("수정하려는 날짜(일)를 입력해 주세요."),
    MODIFY_TIME("언제로 변경하겠습니까?");

    override fun toString(): String {
        return text
    }
}