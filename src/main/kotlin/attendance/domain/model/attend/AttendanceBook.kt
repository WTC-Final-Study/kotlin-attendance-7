package attendance.domain.model.attend

import attendance.data.FileReader
import attendance.domain.model.rules.CampusSchedule
import attendance.domain.model.rules.WarningStatus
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
    fun getCrewAttendUnits(name: String, from: LocalDate, to: LocalDate): List<AttendUnit> {
        val target = records.filter { it.name == name }
        val result: MutableList<AttendUnit> = mutableListOf()

        while (from.isBefore(to)) {
            val record = target.firstOrNull { it.date.isEqual(from) }

            if (!CampusSchedule.isAttendableDate(from)) {
                from.plusDays(1)
                continue
            }
            result.add(AttendUnit(from, record?.time))
            from.plusDays(1)
        }
        return result
    }

    fun getWarningCrew(now: LocalDate): List<CrewAttendance> {
        val grouped = records.filter { it.date.isBefore(now) }.groupBy({ it.name }, { AttendUnit(it.date, it.time) })
        val crewAttendances = grouped.map { (name, units) ->
            CrewAttendance(name, units)
        }

        return crewAttendances.filter { it.warningStatus != WarningStatus.NONE }
    }
}
