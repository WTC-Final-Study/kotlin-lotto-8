package lotto.view

import lotto.constant.message.OutputMessage

object OutputView {

    fun printGeneratedLotto(lotto: List<List<Int>>) {
        println(OutputMessage.GENERATED.toString().format(lotto.size))
        lotto.forEach { numbers ->
            println(numbers)
        }
    }
}