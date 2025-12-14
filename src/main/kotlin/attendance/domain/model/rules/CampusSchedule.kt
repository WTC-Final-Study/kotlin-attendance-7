package attendance.domain.model.rules

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

enum class CampusSchedule(val dayOfWeek: DayOfWeek, val eduTime: TimeSlot, val campusTime: TimeSlot) {
    Mon(
        DayOfWeek.MONDAY,
        TimeSlot(
            start = LocalTime.of(13, 0),
            end = LocalTime.of(18, 0)
        ),
        TimeSlot(
            start = LocalTime.of(8, 0),
            end = LocalTime.of(23, 0)
        )
    ),
    TUE(
        DayOfWeek.TUESDAY,
        TimeSlot(
            start = LocalTime.of(10, 0),
            end = LocalTime.of(18, 0)
        ),
        TimeSlot(
            start = LocalTime.of(8, 0),
            end = LocalTime.of(23, 0)
        )
    ),
    WED(
        DayOfWeek.WEDNESDAY,
        TimeSlot(
            start = LocalTime.of(10, 0),
            end = LocalTime.of(18, 0)
        ),
        TimeSlot(
            start = LocalTime.of(8, 0),
            end = LocalTime.of(23, 0)
        )
    ),
    THUR(
        DayOfWeek.THURSDAY,
        TimeSlot(
            start = LocalTime.of(10, 0),
            end = LocalTime.of(18, 0)
        ),
        TimeSlot(
            start = LocalTime.of(8, 0),
            end = LocalTime.of(23, 0)
        )
    ),
    FRI(
        DayOfWeek.FRIDAY,
        TimeSlot(
            start = LocalTime.of(10, 0),
            end = LocalTime.of(18, 0)
        ),
        TimeSlot(
            start = LocalTime.of(8, 0),
            end = LocalTime.of(23, 0)
        )
    );

    companion object {
        fun calculateLateMinute(date: LocalDate, time: LocalTime?): Int {
            time ?: return Int.MAX_VALUE
            val target = entries.firstOrNull { it.dayOfWeek == date.dayOfWeek } ?: return Int.MAX_VALUE

            return target.eduTime.getDiffFromStart(time)
        }

        fun isAttendableDate(date: LocalDate): Boolean {
            entries.firstOrNull { it.dayOfWeek == date.dayOfWeek } ?: return false
            return !Holiday.isHoliday(date)
        }

        fun isAttendableTime(date: LocalDate, time: LocalTime): Boolean {
            val target = entries.firstOrNull { it.dayOfWeek == date.dayOfWeek } ?: return false

            return target.campusTime.isInRange(time)
        }
    }
}
