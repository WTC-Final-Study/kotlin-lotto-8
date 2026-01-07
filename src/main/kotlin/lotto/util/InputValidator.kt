package lotto.util

import lotto.constant.LottoInfo
import lotto.constant.message.ErrorMessage

object InputValidator {

    fun validatePrice(input: String) {
        require(input.toIntOrNull() != null)
        require(input.toInt() % 1000 == 0)
    }

    fun validateWinningNumbers(input: String) {
        val splitInput = input.split(",")
        require(splitInput.size == 6) { ErrorMessage.NUMBER_COUNT.toString() }
        require(splitInput.all { it.toIntOrNull() != null }) { ErrorMessage.NUMBER_ARRANGE }
        require(splitInput.all { it.toInt() in LottoInfo.MIN_NUMBER.value..LottoInfo.MAX_NUMBER.value }) {
            ErrorMessage.NUMBER_ARRANGE.toString()
        }
        require(splitInput.size == splitInput.toSet().size) { ErrorMessage.NUMBER_DUPLICATE.toString() }
    }

    fun validateBonusNumber(input: String, lotto: List<Int>) {
        require(input.toIntOrNull() != null) { ErrorMessage.BONUS_NUMBER_FORMAT.toString() }
        val bonusNumber = input.toInt()
        require(bonusNumber in 1..45) { ErrorMessage.NUMBER_ARRANGE.toString() }
        require(!lotto.contains(bonusNumber)) {
            ErrorMessage.NUMBER_DUPLICATE.toString()
        }
    }
}