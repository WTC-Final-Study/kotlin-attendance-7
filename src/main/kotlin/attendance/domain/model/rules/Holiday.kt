package attendance.domain.model.rules

import java.time.LocalDate

enum class Holiday(val date: LocalDate) {
    XMAS(LocalDate.of(2024, 12, 25));

    companion object {
        fun isHoliday(date: LocalDate): Boolean {
            return entries.firstOrNull { it.date.isEqual(date) } != null
        }
    }
}
