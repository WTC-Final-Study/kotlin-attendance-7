package attendance.service

import attendance.constant.ErrorMessage
import attendance.model.Attendance
import camp.nextstep.edu.missionutils.DateTimes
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

    fun checkAlreadyAttendance(student: String) {
        val todayMonth = LocalDate.now().month
        val todayDay = LocalDate.now().dayOfMonth
        val today = LocalDate.of(2024, todayMonth, todayDay)
        val filter = attendance.filter { it ->
            it.name == student && it.datetime.month == today.month
                    && it.datetime.year == today.year
                    && it.datetime.dayOfMonth == today.dayOfMonth
        }
        require(filter.isEmpty()) { ErrorMessage.ALREADY_ATTENDANCE.toString() }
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

    fun getAttendanceInfo(name: String, day: String): Attendance? {
        val filter = attendance.filter { it.name == name &&
        it.datetime.dayOfMonth == day.toInt()}
        if(filter.isEmpty()) {
            return null
        }
        return filter.first()
    }

    fun getAttendanceList(name: String): List<Attendance> {
        return attendance.filter { it.name == name }
    }

    fun getStudentList() = studentList.toList()

    fun getAttendanceRecord() = attendance
}