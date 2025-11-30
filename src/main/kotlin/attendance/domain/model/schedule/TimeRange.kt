package attendance.domain.model.schedule

import java.time.LocalTime

data class TimeRange(
    val start: LocalTime,
    val end: LocalTime
)
