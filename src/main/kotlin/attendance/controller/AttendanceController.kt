package attendance.controller

import attendance.model.Attendances
import attendance.util.InputValidator
import attendance.view.InputView
import attendance.view.OutputView

class AttendanceController {
    fun run() {
        val attendances = Attendances()
        var function = ""
        while (true) {
            OutputView.printGreet()
            OutputView.printFunctions()
            function = InputView.inputFunctionNumber()
            InputValidator.validateInputFunction(function)
            if (function == "Q") break
            when (function.toInt()) {
                1 -> {
                    val nickname = InputView.inputNickname()
                    InputValidator.validateNickname(nickname, attendances)
                    val time = InputView.inputTime()
                    InputValidator.validateTime(nickname, attendances)
                    InputValidator.validateModifyTime(time)
                    attendances.addAttendance(nickname, time)
                    OutputView.printCheckAttendance(time)
                }

                2 -> {
                    val nickname = InputView.inputModifyNickname()
                    InputValidator.validateNickname(nickname, attendances)
                    val day = InputView.inputModifyDay()
                    InputValidator.validateModifyDay(day)
                    val time = InputView.inputModifyTime()
                    InputValidator.validateModifyTime(time)
                    val record = attendances.modifyAttendance(nickname, day, time)
                    if (record != null) {
                        OutputView.printModifyAttendance(record, time)
                    } else {
                        println("null")
                    }
                }

                3 -> {
                    val nickname = InputView.inputNickname()
                    InputValidator.validateNickname(nickname, attendances)
                    val attendances = attendances.getAttendance(nickname)
                    OutputView.printAttendance(attendances)
                }

                4 -> {
                    val result = attendances.calculateWarning()
                    OutputView.printWarningList(result)
                }
            }
        }
    }
}