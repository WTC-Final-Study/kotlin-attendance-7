package attendance.controller

import attendance.service.AttendanceManager
import attendance.view.InputView

class AttendanceController {
    fun run() {
        loadFileInfo()
        inputValue()
    }

    private fun inputValue(): String {
        return InputView.readValue()
    }

    private fun loadFileInfo() {
        AttendanceManager.loadFile()
    }
}