package attendance.model

import java.time.LocalDateTime

data class Attendance(
    val name: String,
    val datetime: LocalDateTime,
)