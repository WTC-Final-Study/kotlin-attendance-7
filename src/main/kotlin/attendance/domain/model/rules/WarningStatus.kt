package attendance.domain.model.rules

enum class WarningStatus(val label: String, val threshold: Int, val priority: Int) {
    NONE("없음", 0, 4),
    WARNING("경고", 2, 3),
    INTERVIEW("면담", 3, 2),
    EXPULSION("제적", 5, 1);

    companion object {
        fun getWarningStatus(lateCount: Int, absenceCount: Int): WarningStatus {
            val total = (lateCount / 3) + absenceCount

            return when {
                total > EXPULSION.threshold -> EXPULSION
                total >= INTERVIEW.threshold -> INTERVIEW
                total >= WARNING.threshold -> WARNING
                else -> NONE
            }
        }
    }
}
