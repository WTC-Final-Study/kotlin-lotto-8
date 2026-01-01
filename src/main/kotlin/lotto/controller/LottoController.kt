package lotto.controller

import lotto.constant.message.InputMessage
import lotto.model.LottoNumber
import lotto.service.LottoGenerator
import lotto.validator.InputValidator
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {

    fun run() {
        val price = inputPrice()
        generateLotto(price)
        val winningNumbers = inputWinningNumbers()
        val bonusNumber = inputBonusNumber()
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

    private fun inputWinningNumbers(): LottoNumber {
        while (true) {
            try {
                val numbers = InputView.inputValue(InputMessage.WINNING_NUMBERS.toString())
                InputValidator.validateWinningNumbers(numbers)
                return LottoNumber(numbers.split(",").map { it.toInt() })
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun inputBonusNumber(): Int {
        while (true) {
            try {
                val bonusNumber = InputView.inputValue(InputMessage.BONUS_NUMBERS.toString())
                InputValidator.validateBonusNumber(bonusNumber)
                return bonusNumber.toInt()
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}