package attendance.view

import attendance.constant.message.InputMessage
import camp.nextstep.edu.missionutils.Console

object InputView {

    fun input(text: String): String {
        println(text)
        return Console.readLine()
    }
}