package attendance.view

import attendance.constant.OutputMessage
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

        var firstState = "(출석)"
        var secondState = "(출석)"
        // 월요일 지각 체크
        if (first.first.dayOfWeek.value == 1) {
            if (first.second.isAfter(LocalTime.parse("13:00").plusMinutes(30))) {
                firstState = "(결석)"
            } else if (first.second.isAfter(LocalTime.parse("13:00").plusMinutes(5))) {
                firstState = "(지각)"
            }

            if (parseTime.isAfter(LocalTime.parse("13:00").plusMinutes(30))) {
                secondState = "(결석)"
            } else if (parseTime.isAfter(LocalTime.parse("13:00").plusMinutes(5))) {
                secondState = "(지각)"
            }

        } else {
            if (first.second.isAfter(LocalTime.parse("10:00").plusMinutes(30))) {
                firstState = "(결석)"
            } else if (first.second.isAfter(LocalTime.parse("10:00").plusMinutes(5))) {
                firstState = "(지각)"
            }

            if (parseTime.isAfter(LocalTime.parse("10:00").plusMinutes(30))) {
                secondState = "(결석)"
            } else if (parseTime.isAfter(LocalTime.parse("10:00").plusMinutes(5))) {
                secondState = "(지각)"
            }
        }


        println("$date $dayOfWeek ${first.second} $firstState -> $time ${secondState} 수정 완료!")
    }

    fun printAttendance(attendance: Map<LocalDate, LocalTime>) {
        val todayDate = LocalDate.now().dayOfMonth
        val empty = "--:--"
        var check = 0
        var late = 0
        var noShow = 0

        for (i in 1..todayDate) {
            val date = LocalDate.of(2024, 12, i)
            if (date.dayOfWeek.value <= 5) {
                val formatter = DateTimeFormatter.ofPattern("MM월 dd일")
                val day = date.format(formatter) + " " + printDayOfWeek(date.dayOfWeek.value)
                val time = attendance[date]
                var state = "(출석)"
                if (time == null) {
                    println("$day $empty (결석)")
                    noShow++
                } else {
                    if (date.dayOfWeek.value == 1) {
                        if (time.isAfter(LocalTime.parse("13:00").plusMinutes(30))) {
                            state = "(결석)"
                            noShow++
                        } else if (time.isAfter(LocalTime.parse("13:00").plusMinutes(5))) {
                            state = "(지각)"
                            late++
                        } else {
                            check++
                        }
                    } else {
                        if (time.isAfter(LocalTime.parse("10:00").plusMinutes(30))) {
                            state = "(결석)"
                            noShow++
                        } else if (time.isAfter(LocalTime.parse("10:00").plusMinutes(5))) {
                            state = "(지각)"
                            late++
                        } else {
                            check++
                        }
                    }
                    println("$day $time $state")
                }
            } else continue
        }

        printStateResult(check, late, noShow)
    }

    fun printStateResult(check: Int, late: Int, noShow: Int) {
        println("")
        println("출석 : ${check}회")
        println("지각 : ${late}회")
        println("결석 : ${noShow}회")
        println("")
        when {
            noShow > 5 -> println(OutputMessage.WEEDING.toString())
            noShow >= 3 -> println(OutputMessage.INTERVIEW.toString())
            noShow >= 2 -> println(OutputMessage.WARNING.toString())
        }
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

    fun printWarningList(map: Map<String, Pair<Int, Int>>) {
        println(OutputMessage.WARNING_LIST_TITLE.toString())
        val sorted = mutableMapOf<String, Int>()
        map.forEach { key, value ->
            val total = value.first + value.second
            sorted[key] = total
        }

        val sortedMap = sorted.entries
            .sortedByDescending { it.value }

        sortedMap.forEach { entry ->
            val noShow = map[entry.key]!!.first
            val late = map[entry.key]!!.second
            var state = ""
            val count = noShow + (late / 3)

            if (count > 5) state = "(제적)"
            else if (count >= 3) state = "(면담)"
            else if (count >= 2) state = "(경고)"
            println("- ${entry.key}: 결석 ${noShow}회, 지각 ${late}회 $state")
        }
    }

    private fun todayDate(): String {
        val formatter = DateTimeFormatter.ofPattern("MM월 dd일")
        return DateTimes.now().format(formatter)
    }

    private fun todayDayOfWeek(): String {
        val current = LocalDateTime.now().dayOfWeek.value
        when (current) {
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