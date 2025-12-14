package attendance.model

import attendance.constant.ErrorMessage
import camp.nextstep.edu.missionutils.DateTimes
import java.io.File
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.temporal.TemporalQueries.localDate

class Attendances {
    val attendanceList = mutableMapOf<String, MutableList<Pair<LocalDate, LocalTime>>>()

    init {
        readCsv()
    }

    private fun readCsv() {
        val filePath = "src/main/resources/attendances.csv"
        var lineCount = 0
        File(filePath).readLines().map { line ->
            if (lineCount > 0) {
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

    fun addAttendance(name: String, time: String) {
        val list = attendanceList.getOrDefault(name, mutableListOf())

        val formatter = DateTimeFormatter.ofPattern("YYYY-MM-dd")

        val localDate = LocalDate.parse(DateTimes.now().format(formatter))
        val parseTime = LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"))

        list.add(Pair(localDate, parseTime))
    }

    fun getAttendance(name: String): Map<LocalDate, LocalTime> {
        val userInfo = attendanceList[name]
        val attendanceData = mutableMapOf<LocalDate, LocalTime>()
        userInfo?.let { data ->
            data.forEach { timeData ->
                attendanceData[timeData.first] = timeData.second
            }
        }
        return attendanceData
    }

    fun modifyAttendance(name: String, day: String, time: String): Pair<LocalDate, LocalTime>? {
        val date = LocalDate.of(2024, 12, day.toInt())
        val userInfo = attendanceList[name]
        val dayFormatter = DateTimeFormatter.ofPattern("YYYY-MM-dd")
        val dateFormatLocal = LocalDate.parse(date.format(dayFormatter))

        userInfo?.let { data ->
            data.forEach { timeData ->
                if (timeData.first.equals(dateFormatLocal)) {
                    val pair = timeData
                    data.remove(timeData)
                    val newPair = Pair(dateFormatLocal, LocalTime.parse(time))
                    data.add(newPair)
                    return pair
                }
            }
        }
        return null
    }

    fun calculateWarning(): Map<String, Pair<Int, Int>> {
        val result = mutableMapOf<String, Pair<Int, Int>>()
        attendanceList.forEach { entry ->
            val name = entry.key
            val list = entry.value
            var late = 0
            var noShow = 0
            val today = LocalDate.now().dayOfMonth
            val tmpList = mutableSetOf<Int>()
            list.forEach { (date, time) ->
                tmpList.add(date.dayOfMonth)
            }
            for (i in 1..today) {
                val localDate = LocalDate.of(2024, 12, i)
                if (localDate.dayOfWeek.value > 5) continue
                if (!tmpList.contains(i)) noShow++
            }
            list.forEach { (date, time) ->
                if (date.dayOfWeek.value == 1) {
                    if (time.isAfter(LocalTime.parse("13:00").plusMinutes(30))) {
                        noShow++
                    } else if (time.isAfter(LocalTime.parse("13:00").plusMinutes(5))) {
                        late++
                    }
                } else {
                    if (time.isAfter(LocalTime.parse("10:00").plusMinutes(30))) {
                        noShow++
                    } else if (time.isAfter(LocalTime.parse("10:00").plusMinutes(5))) {
                        late++
                    }
                }
                val value = Pair(noShow, late)
                result[name] = value
            }
        }
        return result
    }
}