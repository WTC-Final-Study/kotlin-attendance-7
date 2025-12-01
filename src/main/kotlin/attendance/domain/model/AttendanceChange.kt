package attendance.domain.model

data class AttendanceChange(
    val before: AttendanceEntry,
    val after: AttendanceEntry
)
