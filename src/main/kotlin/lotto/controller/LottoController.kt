package lotto.controller

import lotto.constant.message.InputMessage
import lotto.constant.value.Rank
import lotto.model.LottoNumber
import lotto.model.Result
import lotto.service.Lotto
import lotto.service.LottoGenerator
import lotto.validator.InputValidator
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {

    fun run() {
        val price = inputPrice()
        generateLotto(price)
        val winningNumbers = inputWinningNumbers()
        val lotto = Lotto(winningNumbers.numbers)
        val bonusNumber = inputBonusNumber(winningNumbers)
        val result = calculateNumber(LottoGenerator.getGenerateNumbers(), bonusNumber, lotto)
        calculateMoney(result, price)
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

    private fun inputBonusNumber(winningNumbers: LottoNumber): Int {
        while (true) {
            try {
                val bonusNumber = InputView.inputValue(InputMessage.BONUS_NUMBERS.toString())
                InputValidator.validateBonusNumber(bonusNumber, winningNumbers)
                return bonusNumber.toInt()
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun calculateNumber(
        lottos: List<LottoNumber>,
        bonusNumber: Int,
        lotto: Lotto): Result {
        val result = lotto.calculateLotto(lottos, bonusNumber)
        OutputView.printResult(result)
        return result
    }

    private fun calculateMoney(result: Result, buyPrice: Int) {
        val total = result.first * Rank.FIRST.prize +
                result.second * Rank.SECOND.prize +
                result.third * Rank.THIRD.prize +
                result.fourth * Rank.FOURTH.prize +
                result.fifth * Rank.FIFTH.prize
        OutputView.printProfit(total, buyPrice)
    }
}