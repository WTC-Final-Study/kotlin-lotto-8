package lotto.controller

import lotto.constant.ErrorMessage
import lotto.constant.InputMessage
import lotto.util.InputValidator
import lotto.view.InputView

class LottoController {

    fun run() {
        val price = inputPrice()
    }

    private fun inputPrice(): Int {
        while (true) {
            try {
                val price = InputView.input(InputMessage.PRICE.toString())
                InputValidator.validatePrice(price)
                return price.toInt()
            } catch (e: IllegalArgumentException) {
                println(ErrorMessage.INVALID_PRICE.toString())
            }
        }
    }
}