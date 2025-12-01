package attendance.domain.model.schedule

import attendance.domain.model.schedule.TimeRange
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime

enum class WTCSchedule(
    val dayOfWeek: DayOfWeek, val educationTime: TimeRange, val campusTime: TimeRange
) {
    MON(
        DayOfWeek.MONDAY,
        TimeRange(
            LocalTime.of(13, 0),
            LocalTime.of(18, 0)
        ),
        TimeRange(
            LocalTime.of(8, 0),
            LocalTime.of(23, 0)
        )
    ),
    TUE(
        DayOfWeek.TUESDAY,
        TimeRange(
            LocalTime.of(10, 0),
            LocalTime.of(18, 0)
        ),
        TimeRange(
            LocalTime.of(8, 0),
            LocalTime.of(23, 0)
        )
    ),
    WED(
        DayOfWeek.WEDNESDAY,
        TimeRange(
            LocalTime.of(10, 0),
            LocalTime.of(18, 0)
        ),
        TimeRange(
            LocalTime.of(8, 0),
            LocalTime.of(23, 0)
        )
    ),
    THUR(
        DayOfWeek.THURSDAY,
        TimeRange(
            LocalTime.of(10, 0),
            LocalTime.of(18, 0)
        ),
        TimeRange(
            LocalTime.of(8, 0),
            LocalTime.of(23, 0)
        )
    ),
    FRI(
        DayOfWeek.FRIDAY,
        TimeRange(
            LocalTime.of(10, 0),
            LocalTime.of(18, 0)
        ),
        TimeRange(
            LocalTime.of(8, 0),
            LocalTime.of(23, 0)
        )
    );

    fun calculateLateTime(time: LocalTime): Int {
        val diff = educationTime.getDiffWithStart(time)

        return diff.coerceAtLeast(0)
    }

    fun isInRange(time: LocalTime): Boolean {
        return campusTime.contains(time)
    }

    companion object {

        fun getLateTime(date: LocalDate, time: LocalTime?): Int {
            val target = entries.firstOrNull { it.dayOfWeek == date.dayOfWeek }
                ?: return Int.MAX_VALUE //주말인 경우

            if (time == null) return Int.MAX_VALUE //출석하지 않은 경우

            return target.calculateLateTime(time)
        }

        fun isOnCampusTime(date: LocalDate, time: LocalTime): Boolean {
            val target = entries.firstOrNull { it.dayOfWeek == date.dayOfWeek }
                ?: return false

            return target.isInRange(time)
        }
    }
}
