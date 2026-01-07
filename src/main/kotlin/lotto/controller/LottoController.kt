package lotto.controller

import lotto.constant.message.ErrorMessage
import lotto.constant.message.InputMessage
import lotto.service.Lotto
import lotto.service.LottoGenerator
import lotto.util.InputValidator
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {

    fun run() {
        val price = inputPrice()
        generateLotto(price)
        OutputView.printGeneratedLotto(LottoGenerator.getGeneratedLotto())
        val lotto = inputWinningNumbers()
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

    private fun generateLotto(price: Int) {
        LottoGenerator.generateLotto(price)
    }

    private fun inputWinningNumbers(): Lotto {
        val input = InputView.input(InputMessage.WINNING_NUMBERS.toString())
        InputValidator.validateWinningNumbers(input)
        return Lotto(input.split(",").map { it.toInt() })
    }
}