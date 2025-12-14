package attendance.view

import attendance.common.DateMapper.toUiString
import attendance.common.contants.OutputMessage
import attendance.domain.model.attend.AttendUnit
import attendance.domain.model.attend.CrewAttendance
import attendance.domain.model.attend.EditResult
import attendance.domain.model.rules.Status
import attendance.domain.model.rules.WarningStatus
import java.time.LocalDate

object OutputView {

    fun displayMenu(today: LocalDate) {
        println(OutputMessage.CHOICE_TITLE.format(today.toUiString()))
        println(OutputMessage.MENU)
    }

    fun attendNamePrompt() {
        println(OutputMessage.ATTEND_NAME_PROMPT)
    }

    fun attendTimePrompt() {
        println(OutputMessage.ATTEND_TIME_PROMPT)
    }

    fun displayAttendResult(result: AttendUnit) {
        println(
            OutputMessage.ATTEND_RESULT.format(
                result.date.toUiString(),
                result.time.toString(),
                result.status.label
            )
        )
    }

    fun editNamePrompt() {
        println(OutputMessage.EDIT_NAME_PROMPT)
    }

    fun editDatePrompt() {
        println(OutputMessage.EDIT_DATE_PROMPT)
    }

    fun editTimePrompt() {
        println(OutputMessage.EDIT_TIME_PROMPT)
    }

    fun displayEditResult(result: EditResult) {
        println(
            OutputMessage.EDIT_RESULT.format(
                result.date.toUiString(),
                result.before.time.toUiString(),
                result.before.status.label,
                result.after.time.toUiString(),
                result.after.status.label
            )
        )
    }

    fun displayCrewRecords(crewAttendance: CrewAttendance) {
        println(OutputMessage.CHECK_CREW_TITLE.format(crewAttendance.name))
        displayRecords(crewAttendance.records)

        println(OutputMessage.CHECK_CREW_STATUS.format(Status.ATTEND.label, crewAttendance.attendCount))
        println(OutputMessage.CHECK_CREW_STATUS.format(Status.LATE.label, crewAttendance.lateCount))
        println(OutputMessage.CHECK_CREW_STATUS.format(Status.ABSENCE.label, crewAttendance.absenceCount))
        println()

        if (crewAttendance.warningStatus == WarningStatus.NONE) return
        println(OutputMessage.CHECK_CREW_WARNING_STATUS.format(crewAttendance.warningStatus.label))
    }

    private fun displayRecords(records: List<AttendUnit>) {
        records.forEach {
            println(OutputMessage.ATTEND_RESULT.format(it.date.toUiString(), it.time.toUiString(), it.status.label))
        }
        println()
    }

    fun displayWarningCrews(crews: List<CrewAttendance>) {
        println(OutputMessage.CHECK_WARNING_TITLE)
        crews.forEach { crew ->
            println(
                OutputMessage.CHECK_WARNING_RESULT.format(
                    crew.name, crew.absenceCount, crew.lateCount, crew.warningStatus.label
                )
            )
        }
    }
}
