package attendance.data

import attendance.domain.model.Attendance
import attendance.domain.model.AttendanceEntry

class AttendanceRepository {
    fun getAttendances(): List<Attendance> {
        val rawData = CsvReader.loadAttendance()

        return rawData.map { raw ->
            Attendance(
                name = raw.name,
                entry = AttendanceEntry(
                    date = raw.dateTimes.toLocalDate(),
                    time = raw.dateTimes.toLocalTime()
                )
            )
        }
    }
}
