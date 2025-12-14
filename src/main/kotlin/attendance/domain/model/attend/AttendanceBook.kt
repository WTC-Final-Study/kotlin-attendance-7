package attendance.domain.model.attend

import attendance.data.FileReader
import java.time.LocalDate
import java.time.LocalTime

class AttendanceBook() {
    private val records: MutableList<Record> = init()

    private fun init(): MutableList<Record> {
        return FileReader.getAttendance().toMutableList()
    }

    fun existCrew(name: String): Boolean {
        return records.firstOrNull { it.name == name } != null
    }

    //1. 출석 확인
    fun alreadyAttend(name: String, date: LocalDate): Boolean {
        return records.firstOrNull { it.name == name && it.date.isEqual(date) } != null
    }

    fun addAttendance(name: String, date: LocalDate, time: LocalTime) {
        val record = Record(name, date, time)
        records.add(record)
    }
}
