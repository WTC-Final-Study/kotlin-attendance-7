package attendance.domain.model

import java.time.LocalDate
import java.time.LocalTime

data class AttendanceEntry(
    val date: LocalDate,
    val time: LocalTime? = null
)
