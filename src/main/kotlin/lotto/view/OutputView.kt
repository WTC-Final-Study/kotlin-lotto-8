package lotto.view

import lotto.constant.message.OutputMessage
import lotto.constant.value.Rank
import lotto.model.LottoNumber
import lotto.model.Result
import java.text.DecimalFormat

object OutputView {

    fun printGenerateNumbers(lottos: List<LottoNumber>) {
        println(OutputMessage.BUY_AMOUNT.toString().format(lottos.size))
        lottos.forEach { lotto ->
            val joinNumber = lotto.numbers.joinToString(", ")
            println("[${joinNumber}]")
        }
        println()
    }

    fun printResult(result: Result) {
        val decimal = DecimalFormat("#,###")
        println(OutputMessage.RESULT_TITLE.toString())
        println(OutputMessage.RANK_NO_BONUS.toString()
            .format(Rank.FIFTH.count, decimal.format(Rank.FIFTH.prize), result.fifth))
        println(OutputMessage.RANK_NO_BONUS.toString()
            .format(Rank.FOURTH.count, decimal.format(Rank.FOURTH.prize), result.fourth))
        println(OutputMessage.RANK_NO_BONUS.toString()
            .format(Rank.THIRD.count, decimal.format(Rank.THIRD.prize), result.third))
        println(OutputMessage.RANK_BONUS.toString()
            .format(Rank.SECOND.count, decimal.format(Rank.SECOND.prize), result.second))
        println(OutputMessage.RANK_NO_BONUS.toString()
            .format(Rank.FIRST.count, decimal.format(Rank.FIRST.prize), result.first))
     }

    fun printProfit(total: Int, buyPrice: Int) {
        val profit = String.format("%.1f", total.toDouble()/buyPrice.toDouble()*100) + "%"
        println(OutputMessage.PROFIT.toString().format(profit))
    }
}