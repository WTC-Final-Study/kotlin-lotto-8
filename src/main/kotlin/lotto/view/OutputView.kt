package lotto.view

import lotto.constant.RankInfo
import lotto.constant.message.OutputMessage
import lotto.model.Rank
import java.text.DecimalFormat

object OutputView {

    fun printGeneratedLotto(lotto: List<List<Int>>) {
        println(OutputMessage.GENERATED.toString().format(lotto.size))
        lotto.forEach { numbers ->
            println(numbers)
        }
    }

    fun printResult(rank: Rank) {
        println(OutputMessage.RESULT_TITLE.toString())
        printRankLine(RankInfo.FIFTH, rank.fifth)
        printRankLine(RankInfo.FOURTH, rank.fourth)
        printRankLine(RankInfo.THIRD, rank.third)
        printBonusRankLine(RankInfo.SECOND, rank.second)
        printRankLine(RankInfo.FIRST, rank.first)
    }

    fun printProfit(profit: String) {
        println(OutputMessage.PROFIT.toString().format(profit))
    }

    private fun printRankLine(rankInfo: RankInfo, count: Int) {
        val decimal = DecimalFormat("#,###")
        println(OutputMessage.RANK.toString().format(
            rankInfo.count, decimal.format(rankInfo.prize), count
        ))
    }

    private fun printBonusRankLine(rankInfo: RankInfo, count: Int) {
        val decimal = DecimalFormat("#,###")
        println(OutputMessage.RANK_BONUS.toString().format(
            rankInfo.count, decimal.format(rankInfo.prize), count
        ))
    }
}