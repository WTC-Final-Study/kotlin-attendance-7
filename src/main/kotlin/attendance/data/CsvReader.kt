package attendance.data

import attendance.common.DateMapper.toDateTimes

object CsvReader {
    private const val ATTENDANCE_PATH = "/attendances.csv"

    fun loadAttendance(): List<AttendanceRaw> {
        val lines = read().drop(1)

        return lines.mapNotNull { line ->
            if (line.isBlank()) return@mapNotNull null

            val (name, dateTime) = line.split(",").map { it.trim() }
            AttendanceRaw(
                name = name,
                dateTimes = dateTime.toDateTimes()
            )
        }
    }

    private fun read(): List<String> {
        val stream = object {}.javaClass.getResourceAsStream(ATTENDANCE_PATH)
            ?: throw IllegalArgumentException("[ERROR] 리소스 없음")

        return stream.bufferedReader().use { it.readLines() }

    }
}
