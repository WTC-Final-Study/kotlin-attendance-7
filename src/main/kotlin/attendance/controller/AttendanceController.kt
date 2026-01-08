package attendance.controller

import attendance.constant.message.ErrorMessage
import attendance.constant.message.InputMessage
import attendance.constant.message.OutputMessage
import attendance.service.RecordManager
import attendance.service.StatManager
import attendance.util.DateManager
import attendance.util.DateTimeParser
import attendance.util.InputValidator
import attendance.util.RecordValidator
import attendance.view.InputView
import attendance.view.OutputView

class AttendanceController {

    fun run() {
        loadRecords()
        while(true) {
            val feature = inputFeature()
            if(feature == "q" || feature == "Q") break
            when(feature.toInt()) {
                1 -> addRecord()
                2 -> modifyRecord()
                3 -> printRecord()
                4 -> printOut()
            }
        }
    }

    private fun loadRecords() {
        RecordManager.loadRecords()
    }

    private fun inputFeature(): String {
        OutputView.printWithTodayDate(OutputMessage.WELCOME.toString())
        val input = InputView.input(InputMessage.FEATURE.toString())
        InputValidator.validateFeature(input)
        return input
    }

    private fun addRecord() {
        if(DateManager.isHolidayToday()) {
            OutputView.printWithTodayDate(ErrorMessage.IS_HOLIDAY.toString())
            return
        }
        val nickname = InputView.input(InputMessage.NICKNAME.toString())
        RecordValidator.validateNickname(nickname)
        RecordValidator.validateNoCheck(nickname)
        val time = InputView.input(InputMessage.ADD_TIME.toString())
        InputValidator.validateTimeFormat(time, DateManager.now())
        val newTime = DateTimeParser.mergeDateAndTime(time)
        val record = RecordManager.addRecord(nickname, newTime)
        OutputView.printNewRecord(record)
    }

    private fun modifyRecord() {
        val nickname = InputView.input(InputMessage.MODIFY_NICKNAME.toString())
        RecordValidator.validateNickname(nickname)
        val day = InputView.input(InputMessage.MODIFY_DAY.toString())
        InputValidator.validateDayFormat(day)
        RecordValidator.validateExistRecord(nickname, day)
        val time = InputView.input(InputMessage.MODIFY_TIME.toString())
        InputValidator.validateTimeFormat(time, DateManager.now().withDayOfYear(day.toInt()))
        val modifyTime = DateTimeParser.mergeDateAndTime(time, DateManager.now().withDayOfYear(day.toInt()))
        val records = RecordManager.modifyRecord(nickname, modifyTime)
        OutputView.printModifyRecord(records)
    }

    private fun printRecord() {
        val nickname = InputView.input(InputMessage.NICKNAME.toString())
        RecordValidator.validateNickname(nickname)
        val day = DateManager.now().dayOfMonth
        OutputView.printRecordTitle(nickname)
        for (i in 1..day) {
            if(!DateManager.isHoliday(i)) {
                val record = RecordManager.getRecordWithDay(nickname, i)
                if (record != null) OutputView.printRecordIsExist(record)
                else OutputView.printRecordIsNotExist(i)
            }
        }
        printStat(nickname)
    }

    private fun printStat(nickname: String) {
        val records = RecordManager.getUserRecords(nickname)
        val statCount = StatManager.calcStatWithNickname(records)
        OutputView.printStatCount(statCount)
        OutputView.printWarn(statCount)
    }

    private fun printOut() {
        val users = RecordManager.getAllUsers()
        val outList = StatManager.calcWarnList(RecordManager.getAllRecords(), users)
        OutputView.printOutList(outList)
    }
}