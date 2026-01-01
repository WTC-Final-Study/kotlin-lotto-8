package lotto.controller

import lotto.message.InputMessage
import lotto.validator.InputValidator
import lotto.view.InputView

class LottoController {

    fun run() {
        val price = inputPrice()
    }

    private fun inputPrice(): String {
        while (true) {
            try {
                val price = InputView.inputValue(InputMessage.PRICE.toString())
                InputValidator.validatePrice(price)
                return price
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}