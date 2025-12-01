package attendance.controller

import attendance.domain.model.AttendanceService
import attendance.view.InputView
import attendance.view.OutputView
import camp.nextstep.edu.missionutils.DateTimes
import java.time.LocalDate
import java.time.LocalTime
import java.time.YearMonth

class Controller {
    lateinit var service: AttendanceService

    //private val today = DateTimes.now().toLocalDate()
    private val today = LocalDate.of(2024, 12, 13)

    fun run() {
        service = AttendanceService()
        while (true) {
            when (choiceMenu()) {
                Menu.ATTEND -> startAttend()

                Menu.EDIT_ATTENDANCE -> startEdit()

                Menu.CHECK_CREW_RECORD -> startCheckAttendance()

                Menu.CHECK_PENALTY -> startCheckPenaltyCrews()

                Menu.QUIT -> return
            }
        }

    }

    private fun choiceMenu(): Menu {
        OutputView.displayMenu(today)
        val input = InputView.read()
        val menu = InputParser.parseMenuChoice(input)
        if (menu == Menu.ATTEND) {
            service.validateAttendableDate(today)
        }
        return menu
    }

    private fun startAttend() {
        val name = getAttendName()
        val time = getAttendTime()
        val result = service.addAttendance(name, today, time)

        OutputView.displayAttendanceResult(result.entry)
    }

    private fun getAttendName(): String {
        OutputView.displayAttendanceNamePrompt()
        val input = InputView.read()
        val name = InputParser.parseName(input)
        service.validateAttendableCrew(name, today)

        return name
    }

    private fun getAttendTime(): LocalTime {
        OutputView.displayAttendanceTimePrompt()
        val input = InputView.read()
        val time = InputParser.parseTime(input)
        service.validateAttendableTime(today, time)

        return time
    }

    private fun startEdit() {
        val name = getEditName()
        val date = getEditDate()
        val time = getEditTime(date)
        val result = service.editAttendance(name, date, time)
        OutputView.displayEditResult(result)
    }

    private fun getEditName(): String {
        OutputView.displayEditNamePrompt()
        val input = InputView.read()
        val name = InputParser.parseName(input)
        service.validateName(name)

        return name
    }

    private fun getEditDate(): LocalDate {
        OutputView.displayEditDatePrompt()
        val input = InputView.read()
        val date = InputParser.parseDate(YearMonth.from(today), input)
        service.validateEditDate(today, date)

        return date
    }

    private fun getEditTime(date: LocalDate): LocalTime {
        OutputView.displayEditTimePrompt()
        val input = InputView.read()
        val time = InputParser.parseTime(input)
        service.validateAttendableTime(date, time)

        return time
    }

    private fun startCheckAttendance() {
        val name = getCheckAttendanceName()
        val result = service.getAttendances(name, today)

        OutputView.displayAttendanceRecord(result)
    }

    private fun getCheckAttendanceName(): String {
        OutputView.displayCheckNamePrompt()
        val input = InputView.read()
        val name = InputParser.parseName(input)
        service.validateName(name)

        return name
    }

    private fun startCheckPenaltyCrews() {
        val result = service.getPenaltyCrews(today)
        OutputView.displayPenaltyCrews(result)
    }
}
