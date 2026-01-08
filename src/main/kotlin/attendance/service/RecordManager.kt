package attendance.service

import attendance.model.Record
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object RecordManager {

    private val records = mutableListOf<Record>()

    fun loadRecords() {
        val file = File("src/main/resources/attendances.csv")
        val datetimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        file.readLines().drop(1).forEach {
            val line = it.split(",")
            val name = line.first()
            val datetime = LocalDateTime.parse(line.last(), datetimeFormatter)
            println(datetime)
        }
    }
}