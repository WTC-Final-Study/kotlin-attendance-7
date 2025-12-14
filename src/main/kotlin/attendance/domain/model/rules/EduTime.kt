package attendance.domain.model.rules

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

enum class EduTime(val dayOfWeek: DayOfWeek, val timeSlot: TimeSlot) {

    Mon(
        DayOfWeek.MONDAY,
        TimeSlot(
            start = LocalTime.of(13, 0),
            end = LocalTime.of(18, 0)
        )
    ),
    TUE(
        DayOfWeek.TUESDAY,
        TimeSlot(
            start = LocalTime.of(10, 0),
            end = LocalTime.of(18, 0)
        )
    ),
    WED(
        DayOfWeek.WEDNESDAY,
        TimeSlot(
            start = LocalTime.of(10, 0),
            end = LocalTime.of(18, 0)
        )
    ),
    THUR(
        DayOfWeek.THURSDAY,
        TimeSlot(
            start = LocalTime.of(10, 0),
            end = LocalTime.of(18, 0)
        )
    ),
    FRI(
        DayOfWeek.FRIDAY,
        TimeSlot(
            start = LocalTime.of(10, 0),
            end = LocalTime.of(18, 0)
        )
    );

    companion object {
        fun calculateLateMinute(date: LocalDate, time: LocalTime?): Int {
            time ?: return Int.MAX_VALUE
            val target = entries.firstOrNull { it.dayOfWeek == date.dayOfWeek } ?: return Int.MAX_VALUE

            return target.timeSlot.getDiffFromStart(time)
        }
    }
}
