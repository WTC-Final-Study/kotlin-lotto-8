package lotto.view

import camp.nextstep.edu.missionutils.Console

object InputView {

    fun inputValue(text: String): String {
        println(text)
        return Console.readLine()
    }
}