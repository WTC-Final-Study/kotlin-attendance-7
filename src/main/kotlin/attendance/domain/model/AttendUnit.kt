package attendance.domain.model

import java.time.LocalDate
import java.time.LocalTime

data class AttendUnit(
    val date: LocalDate,
    val time: LocalTime?
) {
    private val lateMinute get() = EduTime.calculateLateMinute(date, time)
    val status get() = Status.getStatus(lateMinute)
}
