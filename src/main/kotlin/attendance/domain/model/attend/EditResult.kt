package attendance.domain.model.attend

import java.time.LocalDate
import java.time.LocalTime

data class EditResult(
    val date: LocalDate,
    val before: AttendUnit,
    val after: AttendUnit
)
