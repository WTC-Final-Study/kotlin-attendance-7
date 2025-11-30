package attendance.domain.model

import java.time.LocalDate

class AttendanceRecords(
    private val attendances: MutableList<Attendance>
) {
    private val crews = attendances.map { it.name }.toSet()

    fun existsName(name: String): Boolean {
        return crews.contains(name)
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

    fun getAttendancesByName(name: String): List<Attendance> {
        return attendances.filter {
            it.name == name
        }
    }

    fun getAllAttendances(): List<Attendance> {
        return attendances.toList()
    }
}
