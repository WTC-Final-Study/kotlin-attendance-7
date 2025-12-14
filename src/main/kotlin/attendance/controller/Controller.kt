package attendance.controller

import attendance.domain.model.attend.AttendanceBook
import attendance.domain.service.AttendService
import attendance.domain.service.ValidateService
import attendance.view.InputView
import attendance.view.OutputView
import camp.nextstep.edu.missionutils.DateTimes
import java.time.LocalDate
import java.time.LocalTime

class Controller {
    private lateinit var validateService: ValidateService
    private lateinit var attendService: AttendService

    private val today = DateTimes.now().toLocalDate()
    //private val today = LocalDate.of(2024,12,14)
    fun run() {
        val attendanceBook = AttendanceBook()
        validateService = ValidateService(attendanceBook)
        attendService = AttendService(attendanceBook)

        while (true) {
            when (chooseMenu()) {
                Menu.EXIT -> return
                Menu.ATTEND -> attend()
                Menu.EDIT -> edit()
                Menu.CHECK_CREW_RECORD -> checkCrewRecord()
                Menu.CHECK_WARNING_CREW -> checkWarningCrew()
            }
        }
    }

    private fun chooseMenu(): Menu {
        OutputView.displayMenu(today)
        val input = InputView.read()
        return InputParser.parseChoice(input)
    }

    private fun attend() {
        validateService.isAttendableDate(today)
        val name = getAttendName()
        val time = getAttendTime()
        val result = attendService.addAttendance(name, today, time)
        OutputView.displayAttendResult(result)
    }

    private fun getAttendName(): String {
        OutputView.attendNamePrompt()
        val input = InputView.read()
        validateService.isAttendableCrew(input, today)
        return input
    }

    private fun getAttendTime(): LocalTime {
        OutputView.attendTimePrompt()
        val input = InputView.read()
        val time = InputParser.parseTime(input)
        validateService.isAttendableTime(today, time)
        return time
    }

    private fun edit() {
        val name = getEditName()
        val date = getEditDate()
        val time = getEditTime()
        val result = attendService.editAttendance(name, date, time)
        OutputView.displayEditResult(result)
    }

    private fun getEditName(): String {
        OutputView.editNamePrompt()
        val input = InputView.read()
        validateService.validateName(input)
        return input
    }

    private fun getEditDate(): LocalDate {
        OutputView.editDatePrompt()
        val input = InputView.read()
        val date = InputParser.parseDate(today, input)
        validateService.isEditableDate(today, date)
        return date
    }

    private fun getEditTime(): LocalTime {
        OutputView.editTimePrompt()
        val input = InputView.read()
        val time = InputParser.parseTime(input)
        return time
    }

    private fun checkCrewRecord() {
        val name = getCrewName()
        val result = attendService.checkCrewRecord(name, today)
        OutputView.displayCrewRecords(result)
    }

    private fun getCrewName(): String {
        OutputView.attendNamePrompt()
        val input = InputView.read()
        validateService.validateName(input)
        return input
    }

    private fun checkWarningCrew() {
        val result = attendService.checkWarningCrews(today)
        OutputView.displayWarningCrews(result)
    }
}
