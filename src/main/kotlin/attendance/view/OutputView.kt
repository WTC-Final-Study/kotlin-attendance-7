package attendance.view

import attendance.constant.OutState
import attendance.constant.State
import attendance.constant.message.OutputMessage
import attendance.model.Out
import attendance.model.Record
import attendance.model.StatCount
import attendance.util.DateManager
import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object OutputView {

    fun printWithTodayDate(text: String): String {
        val today = DateManager.now()
        val dayOfWeekKR = getDayOfWeekKR(today)
        val dateFormatter = DateTimeFormatter.ofPattern("MM월 d일")
        val todayString = "${today.format(dateFormatter)} $dayOfWeekKR"
        return text.format(todayString)
    }

    fun printNewRecord(record: Record) {
        val recordTime = record.datetime
        val status = record.state
        val dayOfWeekKR = getDayOfWeekKR(recordTime)
        val dateFormatter = DateTimeFormatter.ofPattern("MM월 d일")
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
        println("${recordTime.format(dateFormatter)} $dayOfWeekKR ${recordTime.format(timeFormatter)} $status")
    }

    fun printModifyRecord(records: Pair<Record, Record>) {
        val recordTime = records.first.datetime
        val status = records.first.state
        val dayOfWeekKR = getDayOfWeekKR(recordTime)
        val dateFormatter = DateTimeFormatter.ofPattern("MM월 d일")
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
        println(
            "${recordTime.format(dateFormatter)} $dayOfWeekKR ${recordTime.format(timeFormatter)} $status " +
                    "-> ${records.second.datetime.format(timeFormatter)} ${records.second.state}"
        )
    }

    fun printRecordTitle(nickname: String) {
        println(OutputMessage.RECORD_LIST.toString().format(nickname))
        println()
    }

    fun printRecordIsExist(record: Record) {
        val recordTime = record.datetime
        val status = record.state
        val dayOfWeekKR = getDayOfWeekKR(recordTime)
        val dateFormatter = DateTimeFormatter.ofPattern("MM월 d일")
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
        println("${recordTime.format(dateFormatter)} $dayOfWeekKR ${recordTime.format(timeFormatter)} $status")
    }

    fun printRecordIsNotExist(day: Int) {
        val datetime = DateManager.now().withDayOfMonth(day)
        val dayOfWeekKR = getDayOfWeekKR(datetime)
        val state = State.NOSHOW
        val time = "--:--"
        val dateFormatter = DateTimeFormatter.ofPattern("MM월 d일")
        println("${datetime.format(dateFormatter)} $dayOfWeekKR $time $state")
    }

    fun printStatCount(count: StatCount) {
        println()
        println(OutputMessage.ATTENDANCE.toString().format(count.attendance))
        println(OutputMessage.LATE.toString().format(count.late))
        println(OutputMessage.NOSHOW.toString().format(count.noShow))
    }

    fun printWarn(count: StatCount) {
        println()
        val warnCount = count.noShow + (count.late / 3)
        when {
            warnCount > 5 -> println(OutputMessage.OUT.toString())
            warnCount >= 3 -> println(OutputMessage.TALK.toString())
            warnCount >= 2 -> println(OutputMessage.WARN.toString())
        }
    }

    fun printOutList(outList: List<Out>) {
        println(OutputMessage.OUT_TITLE.toString())
        val outFilter = outList.filter { it.state == OutState.OUT }
        val talkFilter = outList.filter { it.state == OutState.TALK }
        val warnFilter = outList.filter { it.state == OutState.WARN }
        printOutTarget(outFilter)
        printTalkTarget(talkFilter)
        printWarnTarget(warnFilter)
    }

    private fun printOutTarget(out: List<Out>) {
        out.sortedWith(
            compareByDescending<Out> { it.lateCount + it.noShowCount }
                .thenBy { it.nickname }
        ).forEach {
            println("- ${it.nickname}: 결석 ${it.noShowCount}회, 지각 ${it.lateCount}회 (제적)")

        }
    }

    private fun printTalkTarget(out: List<Out>) {
        out.sortedWith(
            compareByDescending<Out> { it.lateCount + it.noShowCount }
                .thenBy { it.nickname }
        ).forEach {
            println("- ${it.nickname}: 결석 ${it.noShowCount}회, 지각 ${it.lateCount}회 (면담)")
        }
    }

    private fun printWarnTarget(out: List<Out>) {
        out.sortedWith(
            compareByDescending<Out> { it.lateCount + it.noShowCount }
                .thenBy { it.nickname }
        ).forEach {
            println("- ${it.nickname}: 결석 ${it.noShowCount}회, 지각 ${it.lateCount}회 (경고)")
        }
    }

    private fun getDayOfWeekKR(datetime: LocalDateTime): String {
        val dayOfWeek = datetime.dayOfWeek
        when (dayOfWeek) {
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