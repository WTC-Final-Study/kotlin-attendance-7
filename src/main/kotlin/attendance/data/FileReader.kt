package attendance.data

import attendance.common.DateMapper.toLocalDate
import attendance.common.DateMapper.toLocalTime
import attendance.domain.model.attend.Record

object FileReader {
    private const val PATH = "/attendances.csv"

    fun getAttendance(): List<Record> {
        val lines = read().drop(1)

        return lines.map {
            val (name, dateTimeStr) = it.split(",")
            val (dateStr, timeStr) = dateTimeStr.split(" ")
            Record(
                name = name,
                date = dateStr.toLocalDate(),
                time = timeStr.toLocalTime()
            )
        }
    }

    private fun read(): List<String> {
        val stream = object {}.javaClass.getResourceAsStream(PATH)
            ?: throw IllegalArgumentException("리소스 없음")
        return stream.bufferedReader().use { it.readLines() }
    }
}
