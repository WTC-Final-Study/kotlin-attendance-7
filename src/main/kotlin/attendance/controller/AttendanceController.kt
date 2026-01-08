package attendance.controller

import attendance.constant.message.InputMessage
import attendance.service.RecordManager
import attendance.util.InputValidator
import attendance.view.InputView
import attendance.view.OutputView

class AttendanceController {

    fun run() {
        loadRecords()
        while(true) {
            val feature = inputFeature()
            if(feature == "q" || feature == "Q") break
        }
    }

    private fun loadRecords() {
        RecordManager.loadRecords()
    }

    private fun inputFeature(): String {
        OutputView.welcome()
        val input = InputView.input(InputMessage.FEATURE.toString())
        InputValidator.validateFeature(input)
        return input
    }
}