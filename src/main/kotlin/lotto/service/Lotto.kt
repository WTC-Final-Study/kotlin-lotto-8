package lotto.service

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

}