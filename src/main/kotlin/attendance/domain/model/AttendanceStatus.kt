package attendance.domain.model

enum class AttendanceStatus(val label: String, val threshold: Int) {
    PRESENT("출석", 0),
    LATE("지각", 5),
    ABSENCE("결석", 30);

    companion object {
        fun getStatus(lateMinute: Int): AttendanceStatus {
            return when {
                lateMinute > ABSENCE.threshold -> ABSENCE
                lateMinute > LATE.threshold -> LATE
                else -> PRESENT
            }
        }
    }
}
