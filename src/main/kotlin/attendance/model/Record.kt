package attendance.model

import attendance.constant.Status
import java.time.LocalDateTime

data class Record(
    val name: String,
    val datetime: LocalDateTime,
    val status: Status
)
