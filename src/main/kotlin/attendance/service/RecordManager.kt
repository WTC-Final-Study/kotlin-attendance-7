package attendance.service

import attendance.constant.Status
import attendance.model.Record
import attendance.util.DateManager
import java.io.File
import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object RecordManager {

    private val records = mutableListOf<Record>()

    fun getRecords() = records

    fun loadRecords() {
        val file = File("src/main/resources/attendances.csv")
        val datetimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        file.readLines().drop(1).forEach {
            val line = it.split(",")
            val name = line.first()
            val datetime = LocalDateTime.parse(line.last(), datetimeFormatter)
            val status = getAttendanceStatus(datetime)
            val record = Record(name, datetime, status)
            records.add(record)
        }
    }

    fun addRecord(nickname: String, time: LocalDateTime): Record {
        val status = getAttendanceStatus(time)
        val record = Record(nickname, time, status)
        records.add(record)
        return record
    }

    fun modifyRecord(nickname: String, time: LocalDateTime): Pair<Record, Record> {
        val before = records.first { it.name == nickname && it.datetime.dayOfMonth == time.dayOfMonth }
        val status = getAttendanceStatus(time)
        val after = Record(nickname, time, status)
        records.remove(before)
        records.add(after)
        return Pair(before, after)
    }

    private fun getAttendanceStatus(datetime: LocalDateTime): Status {
        val dayOfWeek = datetime.dayOfWeek
        val start = if (dayOfWeek == DayOfWeek.MONDAY) datetime.withHour(13).withMinute(0)
            else datetime.withHour(10).withMinute(0)
        when {
            datetime.isAfter(start.plusMinutes(30)) -> return Status.NOSHOW
            datetime.isAfter(start.plusMinutes(5)) -> return Status.LATE
            else -> return Status.ATTENDANCE
        }
    }
}