package attendance.controller

import attendance.constant.ErrorMessage
import attendance.service.AttendanceManager
import attendance.validator.InputValidator
import attendance.view.InputView

class AttendanceController {
    fun run() {
        loadFileInfo()
        while (true) {
            val input = inputValue()
            if(input == "Q") break
        }
    }

    private fun inputValue(): String {
        while (true) {
            try{
                val value = InputView.readValue()
                InputValidator.validateFeature(value)
                return value
            } catch (e: IllegalArgumentException) {
                println(ErrorMessage.INVALID_FORMAT.toString())
            }
        }
    }

    private fun loadFileInfo() {
        AttendanceManager.loadFile()
    }

    private fun choiceValue(input: String) {

    }
}