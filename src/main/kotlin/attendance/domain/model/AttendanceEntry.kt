package attendance.domain.model

import attendance.domain.model.schedule.WTCSchedule
import java.time.LocalDate
import java.time.LocalTime

data class AttendanceEntry(
    val date: LocalDate,
    val time: LocalTime? = null
) {
    private val lateMinute get() = WTCSchedule.getLateTime(date, time)

    val status get() = AttendanceStatus.getStatus(lateMinute)
}
