package lotto.validator

import lotto.constant.message.ErrorMessage

object InputValidator {

    fun validatePrice(price: String) {
        require(price.toIntOrNull() != null) { ErrorMessage.INVALID_FORMAT.toString() }
        require(price.toInt() % 1000 == 0) { ErrorMessage.INVALID_PRICE.toString() }
    }
}