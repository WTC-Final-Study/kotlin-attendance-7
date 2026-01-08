package attendance.service

import attendance.constant.OutState
import attendance.constant.State
import attendance.model.Out
import attendance.model.Record
import attendance.model.StatCount
import attendance.util.DateManager
import java.time.LocalDateTime

object StatManager {

    fun calcStatWithNickname(
        records: List<Record>,
        date: LocalDateTime = DateManager.now()
    ): StatCount {
        var noShow = 0
        val day = date.dayOfMonth
        for (i in 1..day) {
            if (DateManager.isHoliday(i)) continue
            val record = records.firstOrNull() { it.datetime.dayOfMonth == day }
            if (record == null) noShow++
        }
        noShow += records.count { it.state == State.NOSHOW }
        val attendance = records.count { it.state == State.ATTENDANCE }
        val late = records.count { it.state == State.LATE }
        return StatCount(attendance, late, noShow)
    }

    fun calcWarnList(records: List<Record>, users: List<String>): List<Out> {
        val result = mutableListOf<Out>()
        val today = DateManager.now().dayOfMonth
        users.forEach { name ->
            var noShow = 0
            for (i in 1..today) {
                val record = records.firstOrNull { it.name == name && it.datetime.dayOfMonth == i }
                if (record == null) noShow++
            }
            noShow += records.count { it.name == name && it.state == State.NOSHOW }
            val late = records.count { it.name == name && it.state == State.LATE }
            val totalCount = noShow + (late / 3)
            if (totalCount >= 2) {
                result.add(calcOut(name, noShow, late))
            }
        }
        return result
    }

    private fun calcOut(nickname: String, noShow: Int, late: Int): Out {
        val total = noShow + (late / 3)
        val outState = when {
            total > 5 -> OutState.OUT
            total >= 3 -> OutState.TALK
            total >= 2 -> OutState.WARN
            else -> OutState.OUT
        }
        return Out(nickname, noShow, late, outState)
    }
}