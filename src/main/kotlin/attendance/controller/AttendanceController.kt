package attendance.controller

import attendance.model.Attendances
import attendance.util.InputValidator
import attendance.view.InputView
import attendance.view.OutputView

class AttendanceController {
    fun run() {
        // csv 파일 정보
        val attendances = Attendances()
        var function = ""
        while(true) {
            OutputView.printGreet()
            OutputView.printFunctions()
            function = InputView.inputFunctionNumber()
            InputValidator.validateInputFunction(function)
            if(function == "Q") break
            when (function.toInt()) {
                1 -> {
                    val nickname = InputView.inputNickname()
                    InputValidator.validateNickname(nickname, attendances)
                    val time = InputView.inputTime()
                    InputValidator.validateTime(nickname, attendances)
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
                    if(record != null){
                        OutputView.printModifyAttendance(record, time)
                    }else{
                        println("null")
                    }
                }
                3 -> {
                    val nickname = InputView.inputNickname()
                    InputValidator.validateNickname(nickname, attendances)
                    val attendances = attendances.getAttendance(nickname)
                    OutputView.printAttendance(attendances)
                }
            }
        }
    }
}