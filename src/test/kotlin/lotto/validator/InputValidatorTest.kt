package lotto.validator

import lotto.model.LottoNumber
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows

class InputValidatorTest {

    @Test
    fun `금액이 숫자가 아니면 예외가 발생한다`() {
        val price = "24d"
        assertThrows<IllegalArgumentException> {
            InputValidator.validatePrice(price)
        }
    }

    @Test
    fun `금액이 1000원으로 나누어 떨어지지 않으면 예외가 발생한다`() {
        val price = "4500"
        assertThrows<IllegalArgumentException> {
            InputValidator.validatePrice(price)
        }
    }

    @Test
    fun `금액이 정상적으로 입력되면 예외가 발생하지 않는다`() {
        val price = "5000"
        assertDoesNotThrow {
            InputValidator.validatePrice(price)
        }
    }

    @Test
    fun `입력된 당첨번호의 형식이 잘못되면 예외가 발생한다`() {
        val numbers = "123467"
        assertThrows<IllegalArgumentException> {
            InputValidator.validateWinningNumbers(numbers)
        }
    }

    @Test
    fun `숫자의 개수가 6이 아니면 예외가 발생한다`() {
        val numbers = "1,2,3,4,5"
        assertThrows<IllegalArgumentException> {
            InputValidator.validateWinningNumbers(numbers)
        }
    }

    @Test
    fun `숫자가 1-45 범위가 아니면 예외가 발생한다`() {
        val numbers = "1,2,3,500,4,3"
        assertThrows<IllegalArgumentException> {
            InputValidator.validateWinningNumbers(numbers)
        }
    }

    @Test
    fun `숫자가 제대로 입력되면 예외가 발생하지 않는다`() {
        val numbers = "1,2,3,4,5,6"
        assertDoesNotThrow{
            InputValidator.validateWinningNumbers(numbers)
        }
    }

    @Test
    fun `문자가 포함되면 예외가 발생한다`() {
        val numbers = "a,2,3,500,4,3"
        assertThrows<IllegalArgumentException> {
            InputValidator.validateWinningNumbers(numbers)
        }
    }

    @Test
    fun `보너스 번호가 문자로 입력되면 예외가 발생한다`() {
        val number = "adsadd"
        val winningNumbers = LottoNumber(listOf(1,2,3,4,5,6))
        assertThrows<IllegalArgumentException> {
            InputValidator.validateBonusNumber(number, winningNumbers)
        }
    }

    @Test
    fun `보너스 번호의 범위가 1-45를 벗어나면 예외가 발생한다`() {
        val number = "56"
        val winningNumbers = LottoNumber(listOf(1,2,3,4,5,6))
        assertThrows<IllegalArgumentException> {
            InputValidator.validateBonusNumber(number, winningNumbers)
        }
    }

    @Test
    fun `보너스 번호가 제대로 입력되면 예외가 발생하지 않는다`() {
        val number = "10"
        val winningNumbers = LottoNumber(listOf(1,2,3,4,5,6))
        assertDoesNotThrow {
            InputValidator.validateBonusNumber(number, winningNumbers)
        }
    }
}