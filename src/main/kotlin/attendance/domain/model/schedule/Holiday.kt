package attendance.domain.model.schedule

import java.time.LocalDate

enum class Holiday(val label: String, val date: LocalDate) {
    CHRISTMAS("성탄절", LocalDate.of(2024, 12, 25));

    companion object {
        fun isOnHoliday(date: LocalDate): Boolean {
            return entries.any { it.date.isEqual(date) }
        }
    }
}
