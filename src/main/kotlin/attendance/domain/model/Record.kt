package attendance.domain.model

import java.time.LocalDate
import java.time.LocalTime

data class Record(
    val name: String,
    val date: LocalDate,
    val time: LocalTime
)
