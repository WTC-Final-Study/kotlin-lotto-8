package lotto.controller

import lotto.constant.message.InputMessage
import lotto.service.LottoGenerator
import lotto.validator.InputValidator
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {

    fun run() {
        val price = inputPrice()
        generateLotto(price)
    }

    private fun inputPrice(): Int {
        while (true) {
            try {
                val price = InputView.inputValue(InputMessage.PRICE.toString())
                InputValidator.validatePrice(price)
                return price.toInt()
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun generateLotto(price: Int) {
        LottoGenerator.generateLotto(price)
        OutputView.printGenerateNumbers(LottoGenerator.getGenerateNumbers())
    }
}