package attendance.controller

import attendance.view.InputView

class AttendanceController {
    fun run() {
        inputValue()
    }

    private fun inputValue(): String {
        return InputView.readValue()
    }
}