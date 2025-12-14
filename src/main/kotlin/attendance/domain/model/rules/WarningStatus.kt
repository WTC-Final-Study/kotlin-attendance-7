package attendance.domain.model.rules

enum class WarningStatus(val label: String, val threshold: Int) {
    NONE("없음", 0),
    WARNING("경고", 2),
    INTERVIEW("면담", 3),
    EXPULSION("제적", 5);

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
