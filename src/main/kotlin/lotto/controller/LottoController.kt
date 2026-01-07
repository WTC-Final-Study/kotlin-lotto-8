package lotto.controller

import lotto.constant.InputMessage
import lotto.view.InputView

class LottoController {

    fun run() {
        val price = inputPrice()
    }

    private fun inputPrice(): Int {
        while (true) {
            try {
                val price = InputView.input(InputMessage.PRICE.toString())
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}