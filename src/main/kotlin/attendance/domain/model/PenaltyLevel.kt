package attendance.domain.model

enum class PenaltyLevel(val label: String, val threshold: Int) {
    WARNING("경고", 2),
    COUNSELING("면담", 3),
    EXPULSION("제적", 6);

    companion object {
        fun getLevel(lateCount: Int, absenceCount: Int): PenaltyLevel? {
            val totalAbsence = absenceCount + (lateCount / 3)

            return when {
                totalAbsence >= EXPULSION.threshold -> EXPULSION
                totalAbsence >= COUNSELING.threshold -> COUNSELING
                totalAbsence >= WARNING.threshold -> WARNING
                else -> null
            }
        }
    }
}
