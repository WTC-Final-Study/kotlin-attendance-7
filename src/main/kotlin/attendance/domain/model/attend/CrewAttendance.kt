package attendance.domain.model.attend

import attendance.domain.model.rules.Status
import attendance.domain.model.rules.WarningStatus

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
        get() = WarningStatus.Companion.getWarningStatus(lateCount, absenceCount)
}
