package attendance.domain.model

import java.time.LocalTime

data class TimeRange(
    val start: LocalTime,
    val end: LocalTime
)
