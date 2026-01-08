package attendance.view

import camp.nextstep.edu.missionutils.Console

object InputView {

    fun input(text: String): String {
        println(text)
        return Console.readLine()
    }
}