package lotto.controller

import lotto.message.InputMessage
import lotto.view.InputView

class LottoController {

    fun run() {
        inputPrice()
    }

    private fun inputPrice(): String {
        while (true) {
            try {
                val price = InputView.inputValue(InputMessage.PRICE.toString())

            } catch (e: IllegalArgumentException) {

            }
        }
    }
}