package attendance.view

import attendance.constant.InputMessage
import attendance.util.Date
import camp.nextstep.edu.missionutils.Console

object InputView {

    fun readValue(): String {
        val today = Date.getToday()
        println(InputMessage.GREETING.text.format(today))
        println(InputMessage.VALUE.toString())
        return Console.readLine()
    }
}