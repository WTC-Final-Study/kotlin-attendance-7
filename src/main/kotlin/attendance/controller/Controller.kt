package attendance.controller

import attendance.domain.model.attend.AttendanceBook
import attendance.domain.service.AttendService
import attendance.domain.service.ValidateService
import attendance.view.InputView
import attendance.view.OutputView
import camp.nextstep.edu.missionutils.DateTimes
import java.time.LocalTime

class Controller {
    private val attendanceBook = AttendanceBook()
    private val validateService = ValidateService(attendanceBook)
    private val attendService = AttendService(attendanceBook)

    private val today = DateTimes.now().toLocalDate()
    fun run() {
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

    }

    private fun checkCrewRecord() {

    }

    private fun checkWarningCrew() {

    }
}
