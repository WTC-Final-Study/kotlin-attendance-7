package attendance.view

import attendance.constant.OutputMessage
import attendance.model.Attendance
import camp.nextstep.edu.missionutils.DateTimes
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

object OutputView {

    fun attendanceInfo(time: String) {
        val today = LocalDate.of(2024,12, LocalDate.now().dayOfMonth)
        val dateFormatter = DateTimeFormatter.ofPattern("MM월 dd일")
        val date = today.format(dateFormatter)
        val dayOfWeek = getDayOfWeekKR(today)
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
        val localDateTime = LocalTime.parse(time, timeFormatter)
        val status = getLateStatus(dayOfWeek, localDateTime)
        println("$date $dayOfWeek $time $status")
    }

    fun modifyInfo(info: Attendance?, time: String, day: String) {
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
        val dateTime = LocalTime.parse(time, timeFormatter)
        val localDate = LocalDate.of(2024, 12, day.toInt())
        val formatter = DateTimeFormatter.ofPattern("MM월 dd일")
        val dayOfWeek = getDayOfWeekKR(localDate)
        val status = getLateStatus(dayOfWeek, dateTime)
        if(info == null) {
            println("$formatter $dayOfWeek --:-- (결석) -> $time $status 수정 완료!")
        } else {
            val localDateTime = LocalDateTime.of(2024,12,day.toInt(),
                info.datetime.hour, info.datetime.minute).toLocalTime()
            val infoStatus = getLateStatus(dayOfWeek, localDateTime)
            val date = getDate(info.datetime)
            println("$date $infoStatus -> $time $status 수정 완료!")
        }
    }

    fun printRecordList(name: String, list: List<Attendance>) {
        println(OutputMessage.ATTENDANCE_RECORD.toString().format(name))
        var check = 0
        var late = 0
        var no = 0
        for(i in 1..31) {
            val filter = list.filter { it.datetime.dayOfMonth == i}
            val noRecord = "--:-- (결석)"
            if(filter.isNotEmpty()) {
                val date = getDate(filter.first().datetime)
                val dayOfWeek = getDayOfWeekKR(filter.first().datetime.toLocalDate())
                val status = getLateStatus(dayOfWeek, filter.first().datetime.toLocalTime())
                println("$date $status")
                when(status) {
                    "(출석)" -> check++
                    "(지각)" -> late++
                    "(결석)" -> no++
                }
            } else {
                val localDate = LocalDate.of(2024,12,i)
                val dayOfWeek = getDayOfWeekKR(localDate)
                val dateFormatter = DateTimeFormatter.ofPattern("MM월 dd일")
                println("${localDate.format(dateFormatter)} $dayOfWeek $noRecord")
                no++
            }
        }
        printTotalStatus(check, late, no)
    }

    fun printDangerList(list: List<Attendance>, students: List<String>) {
        println(OutputMessage.WARNING_LIST.toString())
    }

    private fun printTotalStatus(check: Int, late: Int, no: Int) {
        println("출석 : ${check}회")
        println("지각 : ${late}회")
        println("결석 : ${no}회")

        val total = (late/3) + no
        if(total > 5) println(OutputMessage.OUT.toString())
        else if(total >= 3) println(OutputMessage.TALK.toString())
        else if(total >= 2) println(OutputMessage.WARN.toString())
    }

    private fun getDate(date: LocalDateTime): String {
        val formatter = DateTimeFormatter.ofPattern("MM월 dd일")
        val day = date.format(formatter)
        val dayOfWeek = getDayOfWeekKR(date.toLocalDate())
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
        return "$day $dayOfWeek ${date.format(timeFormatter)}"
    }

    private fun getDayOfWeekKR(date: LocalDate): String {
        val dayOfWeek = date.dayOfWeek
        return when(dayOfWeek) {
            DayOfWeek.SUNDAY -> "일요일"
            DayOfWeek.MONDAY -> "월요일"
            DayOfWeek.TUESDAY -> "화요일"
            DayOfWeek.WEDNESDAY -> "수요일"
            DayOfWeek.THURSDAY -> "목요일"
            DayOfWeek.FRIDAY -> "금요일"
            DayOfWeek.SATURDAY -> "토요일"
        }
    }

    private fun getLateStatus(dayOfWeek: String, time: LocalTime): String {
        val startMonday = LocalTime.of(13, 0)
        val start = LocalTime.of(10,0)
        if(dayOfWeek == "월요일") {
            if(time.isAfter(startMonday.plusMinutes(30))) return "(결석)"
            else if(time.isAfter(startMonday.plusMinutes(5))) return "(지각)"
            else return "(출석)"
        } else {
            if(time.isAfter(start.plusMinutes(30))) return "(결석)"
            else if(time.isAfter(start.plusMinutes(5))) return "(지각)"
            else return "(출석)"
        }
    }
}