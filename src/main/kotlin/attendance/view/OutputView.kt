package attendance.view

import camp.nextstep.edu.missionutils.DateTimes
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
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

    fun printCheckAttendance(time: String) {
        val date = todayDate()
        val dayOfWeek = todayDayOfWeek()

        println("$date ${dayOfWeek}요일 $time (출석)")
    }

    fun printModifyAttendance(first: Pair<LocalDate, LocalTime>, time: String) {
        val dayFormatter = DateTimeFormatter.ofPattern("MM월 dd일")
        val date = first.first.format(dayFormatter)
        val dayOfWeek = printDayOfWeek(first.first.dayOfWeek.value)
        val parseTime = LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"))

        var firstState  = "(출석)"
        var secondState = "(출석)"
        // 월요일 지각 체크
        if(first.first.dayOfWeek.value == 1) {
            if(first.second.isAfter(LocalTime.parse("13:00").plusMinutes(30))) {
                firstState = "(결석)"
            }
            else if(first.second.isAfter(LocalTime.parse("13:00").plusMinutes(5))) {
                firstState = "(지각)"
            }

            if(parseTime.isAfter(LocalTime.parse("13:00").plusMinutes(30))) {
                secondState = "(결석)"
            }
            else if(parseTime.isAfter(LocalTime.parse("13:00").plusMinutes(5))) {
                secondState = "(지각)"
            }

        }
        else {
            if(first.second.isAfter(LocalTime.parse("10:00").plusMinutes(30))) {
                firstState = "(결석)"
            }
            else if(first.second.isAfter(LocalTime.parse("10:00").plusMinutes(5))) {
                firstState = "(지각)"
            }

            if(parseTime.isAfter(LocalTime.parse("10:00").plusMinutes(30))) {
                secondState = "(결석)"
            }
            else if(parseTime.isAfter(LocalTime.parse("10:00").plusMinutes(5))) {
                secondState = "(지각)"
            }
        }


        println("$date $dayOfWeek ${first.second} $firstState -> $time ${secondState} 수정 완료!")
    }

    fun printDayOfWeek(dayOfWeek: Int): String {
        when (dayOfWeek) {
            1 -> return "월요일"
            2 -> return "화요일"
            3 -> return "수요일"
            4 -> return "목요일"
            5 -> return "금요일"
            6 -> return "토요일"
            7 -> return "일요일"
            else -> return ""
        }
    }

    private fun todayDate(): String {
        val formatter = DateTimeFormatter.ofPattern("MM월 dd일")
        return DateTimes.now().format(formatter)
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