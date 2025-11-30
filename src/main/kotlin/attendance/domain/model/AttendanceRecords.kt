package attendance.domain.model

import java.time.LocalDate

class AttendanceRecords private constructor(
    private val attendances: MutableList<Attendance>
) {
    fun existsName(name: String): Boolean {
        return attendances.any { it.name == name }
    }

    fun isAlreadyAttended(name: String, date: LocalDate): Boolean {
        val target = attendances.find { it.name == name && it.entry.date.isEqual(date) }
            ?: return false
        return target.entry.time != null
    }

    fun addAttendance(new: Attendance) {
        attendances.add(new)
    }

    fun findAttendanceByNameAndDate(name: String, date: LocalDate): Attendance? {
        return attendances.find { it.name == name && it.entry.date.isEqual(date) }
    }

    fun editAttendance(new: Attendance) {
        val idx = attendances.indexOfFirst {
            it.name == new.name && it.entry.date.isEqual(new.entry.date)
        }
        if (idx == -1) {
            addAttendance(new)
            return
        }
        attendances[idx] = new
    }

    fun getAttendanceEntriesByName(name: String): List<AttendanceEntry> {
        return attendances.filter {
            it.name == name
        }.map { it.entry }
    }

    fun getAllAttendances(): List<Attendance> {
        return attendances.toList()
    }

    companion object {
        fun from(attendances: List<Attendance>): AttendanceRecords {
            return AttendanceRecords(attendances.toMutableList())
        }
    }
}
