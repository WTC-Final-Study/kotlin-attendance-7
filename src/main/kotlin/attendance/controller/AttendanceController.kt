package attendance.controller

import attendance.service.RecordManager
import attendance.view.OutputView

class AttendanceController {

    fun run() {
        loadRecords()
        inputFeature()
    }

    private fun loadRecords() {
        RecordManager.loadRecords()
    }

    private fun inputFeature() {
        OutputView.welcome()

    }
}