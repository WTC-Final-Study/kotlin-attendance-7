package attendance.model

import java.io.File
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class Attendances {
    val attendanceList = mutableMapOf<String, MutableList<Pair<LocalDate, LocalTime>>>()

    init {
        readCsv()
    }

    private fun readCsv() {
        val filePath = "src/main/resources/attendances.csv"
        var lineCount = 0
        File(filePath).readLines().map { line ->
            if(lineCount > 0) {
                val data = line.split(",")
                val name = data[0]
                val dateAndTime = data[1].split(" ")
                val date = LocalDate.parse(dateAndTime[0], DateTimeFormatter.ofPattern("yyyy-MM-dd"))
                val time = LocalTime.parse(dateAndTime[1], DateTimeFormatter.ofPattern("HH:mm"))
                val list = attendanceList.getOrDefault(name, mutableListOf())
                list.add(Pair(date, time))
                attendanceList[name] = list
            }
            lineCount++
        }
    }
}