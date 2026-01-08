package attendance.constant

import java.time.LocalDateTime

enum class Time(val text: String) {
    MONDAY_START("13:00"),
    START("10:00"),
    END("18:00");

    override fun toString(): String {
        return text
    }
}