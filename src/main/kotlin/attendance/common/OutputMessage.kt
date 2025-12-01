package attendance.common

enum class OutputMessage(val text: String) {
    MENU_TITLE("오늘은 %s입니다. 기능을 선택해 주세요."),
    MENU("1. 출석 확인\n2. 출석 수정\n3. 크루별 출석 기록 확인\n4. 제적 위험자 확인\nQ. 종료"),

    ATTENDANCE_NAME_PROMPT("닉네임을 입력해 주세요."),

    ATTENDANCE_TIME_PROMPT("등교 시간을 입력해 주세요."),
    ATTENDANCE_RECORD("%s %s (%s)"),

    EDIT_NAME_PROMPT("출석을 수정하려는 크루의 닉네임을 입력해 주세요."),
    EDIT_DATE_PROMPT("수정하려는 날짜(일)를 입력해 주세요."),
    EDIT_TIME_PROMPT("언제로 변경하겠습니까?"),
    EDIT_RESULT("%s %s (%s) -> %s (%s) 수정 완료!"),

    CHECK_ATTENDANCE_NAME_PROMPT("닉네임을 입력해 주세요."),
    CHECK_ATTENDANCE_RESULT_TITLE("이번 달 %s의 출석 기록입니다."),

    CHECK_ATTENDANCE_STATUS("%s: %d회"),
    CHECK_ATTENDANCE_PENALTY_LEVEL("%s 대상자입니다."),

    PENALTY_TITLE("제적 위험자 조회 결과"),
    PENALTY_LEVEL("- %s: 결석 %d회, 지각 %d회 (%s)");

    override fun toString(): String = text

    fun format(vararg args: Any): String {
        return text.format(*args)
    }
}
