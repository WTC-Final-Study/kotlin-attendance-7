package attendance.domain.model.rules

import java.time.Duration
import java.time.LocalTime

data class TimeSlot(
    val start: LocalTime,
    val end: LocalTime
) {
    fun getDiffFromStart(time: LocalTime): Int {
        val duration = Duration.between(start, time)
        return duration.toMinutes().toInt()
    }

    fun isInRange(time: LocalTime): Boolean {
        return !time.isBefore(start) && !time.isAfter(end)
    }
}
