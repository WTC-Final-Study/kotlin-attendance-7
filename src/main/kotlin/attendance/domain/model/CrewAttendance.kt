package attendance.domain.model

data class CrewAttendance(
    val name: String,
    val records: List<AttendUnit>
) {
    val attendCount
        get() = records.count { it.status == Status.ATTEND }

    val lateCount
        get() = records.count { it.status == Status.LATE }
    val absenceCount
        get() = records.count { it.status == Status.ABSENCE }

    val warningStatus
        get() = WarningStatus.getWarningStatus(lateCount, absenceCount)
}
