package attendance.constant.message

enum class OutputMessage(val text: String) {
    WELCOME("오늘은 %s입니다. 기능을 선택해 주세요."),
    RECORD_LIST("이번 달 %s의 출석 기록입니다."),
    ATTENDANCE("출석: %s회"),
    LATE("지각: %s회"),
    NOSHOW("결석: %s회");

    override fun toString(): String {
        return text
    }
}