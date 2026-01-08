package attendance.service

import attendance.constant.State
import attendance.model.Record
import attendance.model.StatCount
import attendance.util.DateManager
import java.time.LocalDate
import java.time.LocalDateTime

object StatManager {

    fun calcStatWithNickname(
        nickname: String,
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
}