package attendance.controller

import attendance.constant.ErrorMessage
import attendance.constant.InputMessage
import attendance.service.AttendanceManager
import attendance.service.DateManager
import attendance.validator.InputValidator
import attendance.view.InputView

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
                // 제적 위험자 확인
            }
        } catch (e: Exception) {
            throw e
        }
    }

    private fun checkAttendance() {
        try {
            DateManager.checkAttendanceDay()
            val nickname = inputNickname()
            AttendanceManager.checkAlreadyAttendance(nickname)
            val attendanceTime = inputTime()
            AttendanceManager.addAttendanceInfo(nickname, attendanceTime)
        } catch (e: Exception) {
            throw e
        }
    }

    private fun inputNickname(): String {
        try {
            val nickname = InputView.readNickName()
            AttendanceManager.checkExistStudent(nickname)
            return nickname
        }catch (e: Exception) {
            throw IllegalArgumentException(ErrorMessage.INVALID_NICKNAME.toString())
        }
    }

    private fun inputTime(): String {
        try {
            val attendanceTime = InputView.readAttendanceTime()
            InputValidator.timeFormatValidator(attendanceTime)
            DateManager.checkAttendanceTime(attendanceTime)
            return attendanceTime
        }catch (e: Exception) {
            throw e
        }
    }

    private fun modifyAttendance() {
        try {
            val nickname = InputView.readInput(InputMessage.MODIFY_NICKNAME.toString())
            AttendanceManager.checkExistStudent(nickname)
        }catch (e: Exception) {
            throw IllegalArgumentException(ErrorMessage.INVALID_NICKNAME.toString())
        }
    }
}