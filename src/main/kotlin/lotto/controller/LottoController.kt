package lotto.controller

import lotto.constant.message.ErrorMessage
import lotto.constant.message.InputMessage
import lotto.model.Rank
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
        val bonusNumber = inputBonusNumber(lotto.getWinningNumbers())
        printResult(lotto, bonusNumber, price)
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
        while (true) {
            try {
                val input = InputView.input(InputMessage.WINNING_NUMBERS.toString())
                InputValidator.validateWinningNumbers(input)
                return Lotto(input.split(",").map { it.toInt() })
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun inputBonusNumber(numbers: List<Int>): Int {
        while (true) {
            try {
                val input = InputView.input(InputMessage.BONUS_NUMBER.toString())
                InputValidator.validateBonusNumber(input, numbers)
                return input.toInt()
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun printResult(lotto: Lotto, bonusNumber: Int, price: Int) {
        val rank = lotto.calculateRank(LottoGenerator.getGeneratedLotto(),
            bonusNumber)
        OutputView.printResult(rank)
        val profit = lotto.calculateProfit(price, rank)
        OutputView.printProfit(profit)
    }
}