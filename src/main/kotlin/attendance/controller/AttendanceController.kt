package attendance.controller

import attendance.service.RecordManager

class AttendanceController {

    fun run() {
        loadRecords()
    }

    private fun loadRecords() {
        RecordManager.loadRecords()
    }
}