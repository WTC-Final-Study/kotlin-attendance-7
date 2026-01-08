package attendance.model

import attendance.constant.State
import java.time.LocalDateTime

data class Record(
    val name: String,
    val datetime: LocalDateTime,
    val state: State
)
