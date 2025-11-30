package attendance.domain.model.schedule

import java.time.Duration
import java.time.LocalTime

data class TimeRange(
    val start: LocalTime,
    val end: LocalTime
) {
    fun contains(time: LocalTime): Boolean {
        return !time.isBefore(start) && !time.isAfter(end)
    }

    fun getDiffWithStart(time: LocalTime): Int {
        val diff = Duration.between(start, time).toMinutes().toInt()
        return diff
    }
}
