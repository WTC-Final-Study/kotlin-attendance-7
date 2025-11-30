package attendance.domain.model.schedule

import attendance.domain.model.schedule.TimeRange
import java.time.DayOfWeek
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
    )
}
