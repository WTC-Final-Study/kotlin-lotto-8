package lotto.service

import camp.nextstep.edu.missionutils.Randoms
import lotto.constant.value.LottoSetting
import lotto.constant.value.Price
import lotto.model.LottoNumber

object LottoGenerator {

    private val generateNumbers = mutableListOf<LottoNumber>()

    fun getGenerateNumbers() = generateNumbers

    fun generateLotto(price: Int) {
        val amount = price / Price.PER_LOTTO.price
        repeat(amount) {
            val numbers = Randoms.pickUniqueNumbersInRange(
                LottoSetting.MIN_NUMBER.value,
                LottoSetting.MAX_NUMBER.value,
                LottoSetting.NUMBER_COUNT.value)
            generateNumbers.add(
                LottoNumber(numbers)
            )
        }
    }
}