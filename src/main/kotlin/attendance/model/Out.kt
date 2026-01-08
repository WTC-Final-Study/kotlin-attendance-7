package attendance.model

import attendance.constant.OutState

data class Out(
    val nickname: String,
    val noShowCount: Int,
    val lateCount: Int,
    val state: OutState
)
