package lotto.service

import lotto.constant.RankInfo
import lotto.model.Rank

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
    }

    fun getWinningNumbers() = numbers

    fun calculateRank(generatedNumbers: List<List<Int>>,
                      bonusNumber: Int): Rank {
        val rank = Rank()
        generatedNumbers.forEach {
            val matchCount = numbers.count { number -> it.contains(number) }
            val isBonusBall = it.contains(bonusNumber)
            when(matchCount) {
                6 -> rank.first++
                5 if isBonusBall -> rank.second++
                5 -> rank.third++
                4 -> rank.fourth++
                3 -> rank.fifth++
            }
        }
        return rank
    }

    fun calculateProfit(price: Int, rank: Rank): String {
        var total = 0
        total += rank.first * RankInfo.FIRST.prize
        total += rank.second * RankInfo.SECOND.prize
        total += rank.third * RankInfo.THIRD.prize
        total += rank.fourth * RankInfo.FOURTH.prize
        total += rank.fifth * RankInfo.FIFTH.prize
        return String.format("%.1f", total/price.toDouble() * 100)
    }
}