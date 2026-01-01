package lotto.validator

import lotto.constant.message.ErrorMessage
import lotto.constant.value.LottoSetting
import lotto.model.LottoNumber
import lotto.service.Lotto

object InputValidator {

    fun validatePrice(price: String) {
        require(price.toIntOrNull() != null) { ErrorMessage.INVALID_FORMAT.toString() }
        require(price.toInt() % 1000 == 0) { ErrorMessage.INVALID_PRICE.toString() }
    }

    fun validateWinningNumbers(numbers: String) {
        require(numbers.contains(",")) { ErrorMessage.INVALID_NUMBERS.toString() }
        require(numbers.split(",").size == LottoSetting.NUMBER_COUNT.value) {
            ErrorMessage.INVALID_NUMBERS_COUNT.toString()
        }
        require(numbers.split(",").size ==
        numbers.split(",").toSet().size) { ErrorMessage.INVALID_DUPLICATE_NUMBER.toString() }
        require(numbers.split(",").map { it.toInt() }
            .all { it in 1..45 }) {
            ErrorMessage.INVALID_NUMBER_ARRANGE.toString()
        }
    }

    fun validateBonusNumber(number: String, winningNumbers: LottoNumber) {
        require(number.toIntOrNull() != null) { ErrorMessage.INVALID_FORMAT.toString() }
        require(number.toInt() in 1..45) { ErrorMessage.INVALID_NUMBER_ARRANGE.toString() }
        require(!winningNumbers.numbers.contains(number.toInt())) { ErrorMessage.INVALID_BONUS_NUMBER.toString() }
    }
}