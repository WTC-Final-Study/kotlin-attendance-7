package attendance.controller

import attendance.model.Attendances
import attendance.util.InputValidator
import attendance.view.InputView
import attendance.view.OutputView

class AttendanceController {
    fun run() {
        // csv 파일 정보
        val attendanceData = Attendances()
        OutputView.printGreet()
        OutputView.printFunctions()
        val function = InputView.inputFunctionNumber()
        InputValidator.validateInputFunction(function)
        when (function.toInt()) {
            1 -> {
                val nickname = InputView.inputNickname()
            }
        }
    }
}