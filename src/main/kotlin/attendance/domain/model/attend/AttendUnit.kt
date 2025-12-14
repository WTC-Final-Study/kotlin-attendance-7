package attendance.domain.model.attend

import attendance.domain.model.rules.EduTime
import attendance.domain.model.rules.Status
import java.time.LocalDate
import java.time.LocalTime

data class AttendUnit(
    val date: LocalDate,
    val time: LocalTime?
) {
    private val lateMinute get() = EduTime.Companion.calculateLateMinute(date, time)
    val status get() = Status.Companion.getStatus(lateMinute)
}
