package attendance.domain.model

data class CrewAttendance(
    val name: String,
    val entries: List<AttendanceEntry>
) {
    val presentCount get() = entries.count { it.status == AttendanceStatus.PRESENT }
    val lateCount get() = entries.count { it.status == AttendanceStatus.LATE }
    val absenceCount get() = entries.count { it.status == AttendanceStatus.ABSENCE }
    val penaltyLevel get() = PenaltyLevel.getLevel(lateCount, absenceCount)

    fun getCount(status: AttendanceStatus): Int =
        when (status) {
            AttendanceStatus.PRESENT -> presentCount
            AttendanceStatus.LATE -> lateCount
            AttendanceStatus.ABSENCE -> absenceCount
        }
}
