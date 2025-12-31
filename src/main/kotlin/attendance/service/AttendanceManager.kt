package attendance.service

import attendance.model.Attendance
import java.io.File
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object AttendanceManager {

    val attendance = mutableListOf<Attendance>()
    val studentList = mutableSetOf<String>()

    fun loadFile() {
        val file = File("src/main/resources/attendances.csv")
        file.readLines().drop(1).forEach { line ->
            val (name, datetime) = line.split(",")
            val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
            val localDateTime = LocalDateTime.parse(datetime, formatter)
            val newAttendance = Attendance(
                name = name,
                datetime = localDateTime
            )
            studentList.add(name)
            attendance.add(newAttendance)
        }
    }

    fun checkExistStudent(student: String) {
        require(studentList.contains(student))
    }

    fun addAttendanceInfo(name: String, time: String) {
        val timeSplit = time.split(":").map { it.toInt() }
        val todayMonth = LocalDate.now().month
        val todayDay = LocalDate.now().dayOfMonth
        val newTime = LocalDateTime.of(2024, todayMonth, todayDay, timeSplit[0], timeSplit[1])
        val newAttendanceInfo = Attendance(
            name = name,
            datetime = newTime
        )
        attendance.add(newAttendanceInfo)
    }
}