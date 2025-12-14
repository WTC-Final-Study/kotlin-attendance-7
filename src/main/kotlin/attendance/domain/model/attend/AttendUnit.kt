package attendance.domain.model.attend

import attendance.domain.model.rules.CampusSchedule
import attendance.domain.model.rules.Status
import java.time.LocalDate
import java.time.LocalTime

data class AttendUnit(
    val date: LocalDate,
    val time: LocalTime?
) {
    private val lateMinute get() = CampusSchedule.calculateLateMinute(date, time)
    val status get() = Status.getStatus(lateMinute)
}
