package attendance.view

import attendance.constant.message.OutputMessage
import attendance.model.Record
import attendance.util.DateManager
import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object OutputView {

    fun printWithTodayDate(text: String) {
        val today = DateManager.now()
        val dayOfWeekKR = getDayOfWeekKR(today)
        val dateFormatter = DateTimeFormatter.ofPattern("MM월 d일")
        val todayString = "${today.format(dateFormatter)} $dayOfWeekKR"
        println(text.format(todayString))
    }

    fun printNewRecord(record: Record) {
        val recordTime = record.datetime
        val status = record.status
        val dayOfWeekKR = getDayOfWeekKR(recordTime)
        val dateFormatter = DateTimeFormatter.ofPattern("MM월 d일")
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
        println("${recordTime.format(dateFormatter)} $dayOfWeekKR ${recordTime.format(timeFormatter)} $status")
    }

    fun printModifyRecord(records: Pair<Record, Record>) {
        val recordTime = records.first.datetime
        val status = records.first.status
        val dayOfWeekKR = getDayOfWeekKR(recordTime)
        val dateFormatter = DateTimeFormatter.ofPattern("MM월 d일")
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
        println("${recordTime.format(dateFormatter)} $dayOfWeekKR ${recordTime.format(timeFormatter)} $status " +
                "-> ${records.second.datetime.format(timeFormatter)} ${records.second.status}")
    }

    private fun getDayOfWeekKR(datetime: LocalDateTime): String {
        val dayOfWeek = datetime.dayOfWeek
        when(dayOfWeek) {
            DayOfWeek.MONDAY -> return "월요일"
            DayOfWeek.TUESDAY -> return "화요일"
            DayOfWeek.WEDNESDAY -> return "수요일"
            DayOfWeek.THURSDAY -> return "목요일"
            DayOfWeek.FRIDAY -> return "금요일"
            DayOfWeek.SATURDAY -> return "토요일"
            DayOfWeek.SUNDAY -> return "일요일"
        }
    }
}