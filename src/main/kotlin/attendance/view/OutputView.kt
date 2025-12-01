package attendance.view

import attendance.common.DateMapper.toUiString
import attendance.domain.model.AttendanceChange
import attendance.domain.model.AttendanceEntry
import attendance.domain.model.AttendanceStatus
import attendance.domain.model.CrewAttendance
import attendance.domain.model.PenaltyLevel
import java.time.LocalDate

object OutputView {

    fun displayMenu(today: LocalDate) {
        println(OutputMessage.MENU_TITLE.format(today.toUiString()))
        println(OutputMessage.MENU)
    }

    fun displayAttendanceNamePrompt() {
        println(OutputMessage.ATTENDANCE_NAME_PROMPT)
    }

    fun displayAttendanceTimePrompt() {
        println(OutputMessage.ATTENDANCE_TIME_PROMPT)
    }

    fun displayAttendanceResult(entry: AttendanceEntry) {
        val formattedDate = entry.date.toUiString()
        val formattedTime = entry.time.toUiString()
        println(OutputMessage.ATTENDANCE_RECORD.format(formattedDate, formattedTime, entry.status.label))
        println()
    }

    fun displayEditNamePrompt() {
        println(OutputMessage.EDIT_NAME_PROMPT)
    }

    fun displayEditDatePrompt() {
        println(OutputMessage.EDIT_DATE_PROMPT)
    }

    fun displayEditTimePrompt() {
        println(OutputMessage.EDIT_TIME_PROMPT)
    }

    fun displayEditResult(change: AttendanceChange) {
        val before = change.before
        val after = change.after

        println(
            OutputMessage.EDIT_RESULT.format(
                before.date.toUiString(),
                before.time.toUiString(),
                before.status.label,
                after.time.toUiString(),
                after.status.label
            )
        )
    }

    fun displayCheckNamePrompt() {
        println(OutputMessage.CHECK_ATTENDANCE_NAME_PROMPT)
    }

    fun displayAttendanceRecord(record: CrewAttendance) {
        println(OutputMessage.CHECK_ATTENDANCE_RESULT_TITLE.format(record.name))
        displayAttendanceRecords(record.entries)
        AttendanceStatus.entries.forEach { status ->
            println(
                OutputMessage.CHECK_ATTENDANCE_STATUS.format(
                    status.label, record.getCount(status)
                )
            )
        }
        if (record.penaltyLevel != PenaltyLevel.NONE) {
            println(OutputMessage.CHECK_ATTENDANCE_PENALTY_LEVEL.format(record.penaltyLevel.label))
        }
    }


    private fun displayAttendanceRecords(entries: List<AttendanceEntry>) {
        entries.forEach { entry ->
            println(
                OutputMessage.ATTENDANCE_RECORD.format(
                    entry.date.toUiString(),
                    entry.time.toUiString(),
                    entry.status.label
                )
            )
        }
    }

    fun displayPenaltyCrews(crews: List<CrewAttendance>) {
        println(OutputMessage.PENALTY_TITLE)
        crews.forEach { crew ->
            println(
                OutputMessage.PENALTY_LEVEL.format(
                    crew.name, crew.absenceCount, crew.lateCount, crew.penaltyLevel.label
                )
            )
        }
    }

    fun displayError(message: String) {
        println(message)
    }
}
