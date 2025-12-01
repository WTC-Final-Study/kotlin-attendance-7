package attendance.domain.model

enum class PenaltyLevel(val label: String, val threshold: Int, val warningLevel: Int) {
    NONE("대상 아님", 0, 0),
    WARNING("경고", 2, 1),
    COUNSELING("면담", 3, 2),
    EXPULSION("제적", 6, 3);

    companion object {
        fun getLevel(lateCount: Int, absenceCount: Int): PenaltyLevel {
            val totalAbsence = absenceCount + (lateCount / 3)

            return when {
                totalAbsence >= EXPULSION.threshold -> EXPULSION
                totalAbsence >= COUNSELING.threshold -> COUNSELING
                totalAbsence >= WARNING.threshold -> WARNING
                else -> NONE
            }
        }
    }
}
