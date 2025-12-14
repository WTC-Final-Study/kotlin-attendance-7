package attendance.controller

import attendance.view.InputView
import attendance.view.OutputView

class AttendanceController {
    fun run() {
        OutputView.printGreet()
        OutputView.printFunctions()
        println(InputView.input())
    }
}