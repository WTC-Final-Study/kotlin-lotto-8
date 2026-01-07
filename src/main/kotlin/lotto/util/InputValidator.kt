package lotto.util

import lotto.constant.message.ErrorMessage

object InputValidator {

    fun validatePrice(input: String) {
        require(input.toIntOrNull() != null)
        require(input.toInt() % 1000 == 0)
    }
}