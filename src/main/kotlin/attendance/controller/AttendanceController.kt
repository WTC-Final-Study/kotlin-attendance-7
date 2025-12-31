package attendance.controller

import attendance.constant.ErrorMessage
import attendance.constant.InputMessage
import attendance.service.AttendanceManager
import attendance.service.DateManager
import attendance.validator.InputValidator
import attendance.view.InputView
import attendance.view.OutputView

class AttendanceController {
    fun run() {
        loadFileInfo()
        while (true) {
            try {
                val input = inputValue()
                if (input == "Q") break
                executeValue(input)
            } catch (e: Exception) {
                println(e.message)
                break
            }
        }
    }

    private fun inputValue(): String {
        try {
            val value = InputView.readValue()
            InputValidator.validateFeature(value)
            return value
        }catch (e: Exception) {
            throw IllegalArgumentException(ErrorMessage.INVALID_FORMAT.toString())
        }

    }

    private fun loadFileInfo() {
        AttendanceManager.loadFile()
    }

    private fun executeValue(input: String) {
        try{
            when (input) {
                // 출석 확인
                "1" -> checkAttendance()
                // 출석 수정
                "2" -> modifyAttendance()
                // 출석 기록
                "3" -> printRecord()
                // 제적 위험자 확인
                "4" -> printWarnList()
            }
        } catch (e: Exception) {
            throw e
        }
    }

    private fun printWarnList() {
        val attendances = AttendanceManager.getAttendanceRecord()
        val students = AttendanceManager.getStudentList()
        OutputView.printDangerList(attendances, students)
    }

    private fun printRecord() {
        val nickname = inputNickname(InputMessage.NICKNAME.toString())
        val recordList = AttendanceManager.getAttendanceList(nickname)
        OutputView.printRecordList(nickname, recordList)
    }

    private fun checkAttendance() {
        try {
            DateManager.checkAttendanceDay()
            val nickname = inputNickname(InputMessage.NICKNAME.toString())
            AttendanceManager.checkAlreadyAttendance(nickname)
            val attendanceTime = inputTime(InputMessage.ATTENDANCE_TIME.toString())
            AttendanceManager.addAttendanceInfo(nickname, attendanceTime)
            OutputView.attendanceInfo(attendanceTime)
        } catch (e: Exception) {
            throw e
        }
    }

    private fun inputNickname(text: String): String {
        try {
            val nickname = InputView.readInput(text)
            AttendanceManager.checkExistStudent(nickname)
            return nickname
        }catch (e: Exception) {
            throw IllegalArgumentException(ErrorMessage.INVALID_NICKNAME.toString())
        }
    }

    private fun inputTime(text:String) : String {
        try {
            val attendanceTime = InputView.readInput(text)
            InputValidator.timeFormatValidator(attendanceTime)
            DateManager.checkAttendanceTime(attendanceTime)
            return attendanceTime
        }catch (e: Exception) {
            throw e
        }
    }

    private fun modifyAttendance() {
        try {
            val nickname = inputNickname(InputMessage.MODIFY_NICKNAME.toString())
            val day = inputModifyDay()
            val time = inputTime(InputMessage.MODIFY_TIME.toString())
            val attendance = AttendanceManager.getAttendanceInfo(nickname, day)
            OutputView.modifyInfo(attendance, time, day)
        }catch (e: Exception) {
            throw e
        }
    }

    private fun inputModifyDay(): String {
        try {
            val day = InputView.readInput(InputMessage.MODIFY_DAY.toString())
            InputValidator.validateDay(day)
            DateManager.checkModifyDay(day)
            return day
        } catch (e: Exception) {
            throw IllegalArgumentException(e.message, e)
        }
    }
}