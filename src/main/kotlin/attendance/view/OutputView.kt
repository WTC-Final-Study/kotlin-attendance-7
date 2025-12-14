package attendance.view

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object OutputView {
    fun printGreet() {
        val date = todayDate()
        println("오늘은 ${date} ${todayDayOfWeek()}요일입니다. 기능을 선택해주세요.")
    }

    fun printFunctions() {
        println("1. 출석 확인")
        println("2. 출석 수정")
        println("3. 크루별 출석 기록 확인")
        println("4. 제적 위험자 확인")
        println("Q. 종료")
    }

    private fun todayDate(): String {
        val current = LocalDateTime.now()

        val formatter = DateTimeFormatter.ofPattern("MM월 dd일")
        val formatted = current.format(formatter)

        return formatted
    }

    private fun todayDayOfWeek(): String {
        val current = LocalDateTime.now().dayOfWeek.value
        when(current) {
            1 -> return "월"
            2 -> return "화"
            3 -> return "수"
            4 -> return "목"
            5 -> return "금"
            6 -> return "토"
            7 -> return "일"
            else -> return " "
        }
    }
}