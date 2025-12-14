package attendance.domain.model.rules

enum class Status(val label: String, val time: Int) {
    ATTEND("출석", 0),
    LATE("지각", 5),
    ABSENCE("결석", 30);

    companion object {
        fun getStatus(lateM: Int): Status {
            return when {
                lateM > ABSENCE.time -> ABSENCE
                lateM > LATE.time -> LATE
                else -> ATTEND
            }
        }
    }
}
