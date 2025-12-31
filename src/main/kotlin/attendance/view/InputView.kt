package attendance.view

import attendance.constant.InputMessage
import attendance.service.DateManager
import camp.nextstep.edu.missionutils.Console

object InputView {

    fun readValue(): String {
        val today = DateManager.getToday()
        println(InputMessage.GREETING.text.format(today))
        println(InputMessage.VALUE.toString())
        return Console.readLine()
    }

    fun readInput(text: String): String {
        println(text)
        return Console.readLine()
    }
}