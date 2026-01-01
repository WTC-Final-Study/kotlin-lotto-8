package lotto.view

import lotto.constant.message.OutputMessage
import lotto.model.LottoNumber

object OutputView {

    fun printGenerateNumbers(lottos: List<LottoNumber>) {
        println(OutputMessage.BUY_AMOUNT.toString().format(lottos.size))
        lottos.forEach { lotto ->
            val joinNumber = lotto.numbers.joinToString(", ")
            println("[${joinNumber}]")
        }
        println()
    }
}