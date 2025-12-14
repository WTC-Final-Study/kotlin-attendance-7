package attendance.view

import attendance.constant.InputMessage
import camp.nextstep.edu.missionutils.Console

object InputView {
    fun inputFunctionNumber(): String {
        return Console.readLine()
    }

    fun inputNickname(): String {
        println(InputMessage.INPUT_NICKNAME.toString())
        return Console.readLine()
    }

    fun inputTime(): String {
        println(InputMessage.INPUT_TIME.toString())
        return Console.readLine()
    }

    fun inputModifyNickname(): String {
        println(InputMessage.INPUT_MODIFY_NICKNAME.toString())
        return Console.readLine()
    }

    fun inputModifyDay(): String {
        println(InputMessage.INPUT_MODIFY_DAY.toString())
        return Console.readLine()
    }

    fun inputModifyTime(): String {
        println(InputMessage.INPUT_MODIFY_TIME.toString())
        return Console.readLine()
    }
}