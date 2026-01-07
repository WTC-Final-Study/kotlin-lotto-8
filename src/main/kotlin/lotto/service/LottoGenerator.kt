package lotto.service

import camp.nextstep.edu.missionutils.Randoms
import lotto.constant.LottoInfo

object LottoGenerator {

    private val generatedLotto = mutableListOf<List<Int>>()

    fun getGeneratedLotto() = generatedLotto

    fun generateLotto(price: Int) {
        val amount = price / LottoInfo.PRICE.value
        repeat(amount) {
            generatedLotto.add(Randoms.pickUniqueNumbersInRange(
                LottoInfo.MIN_NUMBER.value,
                LottoInfo.MAX_NUMBER.value,
                LottoInfo.COUNT.value))
        }
    }
}