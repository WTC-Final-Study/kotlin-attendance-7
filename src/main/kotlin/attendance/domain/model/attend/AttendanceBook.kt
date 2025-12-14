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

    fun getRecord(name: String, date: LocalDate): Record? {
        return records.firstOrNull { it.name == name && it.date.isEqual(date) }
    }

    //1. 출석 확인
    fun alreadyAttend(name: String, date: LocalDate): Boolean {
        return records.firstOrNull { it.name == name && it.date.isEqual(date) } != null
    }

    fun addAttendance(name: String, date: LocalDate, time: LocalTime) {
        val record = Record(name, date, time)
        records.add(record)
    }

    //2. 출석 수정
    fun editAttendance(name: String, date: LocalDate, time: LocalTime) {
        val targetIdx = records.indexOfFirst { it.name == name && it.date.isEqual(date) }
        if (targetIdx < 0) {
            addAttendance(name, date, time)
            return
        }

        records[targetIdx] = Record(name, date, time)
    }

    //3. 크루별 출석 기록 확인
    fun getCrewRecords(name: String): List<Record> {
        return records.filter { it.name == name }
    }
}
