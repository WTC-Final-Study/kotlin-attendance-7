package attendance.controller

import attendance.model.Attendances
import attendance.util.InputValidator
import attendance.view.InputView
import attendance.view.OutputView

class AttendanceController {
    fun run() {
        OutputView.printGreet()
        OutputView.printFunctions()
        val function = InputView.inputFunctionNumber()
        InputValidator.validateInputFunction(function)
        val attendanceData = Attendances()
    }
}