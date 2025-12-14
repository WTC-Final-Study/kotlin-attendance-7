package attendance.view

import attendance.constant.OutputMessage
import camp.nextstep.edu.missionutils.Console

object InputView {
    fun inputFunctionNumber(): String {
        return Console.readLine()
    }

    fun inputNickname(): String {
        println(OutputMessage.INPUT_NICKNAME.toString())
        return Console.readLine()
    }
}