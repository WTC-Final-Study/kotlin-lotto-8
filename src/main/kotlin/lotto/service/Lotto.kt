package lotto.service

import lotto.model.LottoNumber
import lotto.model.Result

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
    }

    fun calculateLotto(lottos: List<LottoNumber>, bonusNumber: Int): Result {
        val result = Result(0,0,0,0,0)
        lottos.forEach { lotto ->
            val sameCount = sameNumberCount(lotto.numbers)
            when(sameCount) {
                6 -> result.first++
                5 if isContainsBonusNumber(lotto, bonusNumber) -> result.second++
                5 -> result.third++
                4 -> result.fourth++
                3 -> result.third++
            }
        }
        return result
    }

    private fun sameNumberCount(lotto: List<Int>): Int {
        return lotto.count { numbers.contains(it) }
    }

    private fun isContainsBonusNumber(lotto: LottoNumber, bonusNumber: Int): Boolean {
        return lotto.numbers.contains(bonusNumber)
    }
}