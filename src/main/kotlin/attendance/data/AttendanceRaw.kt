package attendance.data

import java.time.LocalDateTime

data class AttendanceRaw(
    val name: String,
    val dateTimes: LocalDateTime
)
