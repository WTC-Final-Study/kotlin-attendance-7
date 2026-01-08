package attendance.constant.message

enum class OutputMessage(val text: String) {
    WELCOME("오늘은 %s입니다. 기능을 선택해 주세요."),
    RECORD_LIST("이번 달 %s의 출석 기록입니다."),
    ATTENDANCE("출석: %s회"),
    LATE("지각: %s회"),
    NOSHOW("결석: %s회"),
    OUT("제적 대상자입니다."),
    TALK("면담 대상자입니다."),
    WARN("경고 대상자입니다."),
    OUT_TITLE("제적 위험자 조회 결과");

    override fun toString(): String {
        return text
    }
}