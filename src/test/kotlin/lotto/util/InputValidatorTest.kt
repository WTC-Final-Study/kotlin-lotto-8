package lotto.util

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows

class InputValidatorTest {

    @Test
    fun `구매금액이 숫자가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "dsasd"
            InputValidator.validatePrice(input)
        }
    }

    @Test
    fun `구매 금액이 1000 으로 나누어지지 않으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "5530003"
            InputValidator.validatePrice(input)
        }
    }

    @Test
    fun `구매 금액이 1000으로 나누어 떨어지면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "5500000"
            InputValidator.validatePrice(input)
        }
    }

    @Test
    fun `당첨 번호에 문자가 포함되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "asd,42,1,3,4,5"
            InputValidator.validateWinningNumbers(input)
        }
    }

    @Test
    fun `당첨 번호가 6개가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "1,2,3,4,5"
            InputValidator.validateWinningNumbers(input)
        }
    }

    @Test
    fun `당첨 번호가 중복되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "1,2,3,4,5,5"
            InputValidator.validateWinningNumbers(input)
        }
    }

    @Test
    fun `당첨 번호가 정상적으로 입력되면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "1,2,3,4,5,6"
            InputValidator.validateWinningNumbers(input)
        }
    }

    @Test
    fun `보너스 번호가 문자이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "a"
            val lotto = listOf(listOf(1,2,3,4,5,6))
            InputValidator.validateBonusNumber(input, lotto)
        }
    }

    @Test
    fun `보너스 번호가 1,45 범위가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "50"
            val lotto = listOf(listOf(1,2,3,4,5,6))
            InputValidator.validateBonusNumber(input, lotto)
        }
    }

    @Test
    fun `보너스 번호가 당첨 번호와 중복되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "4"
            val lotto = listOf(listOf(1,2,3,4,5,6))
            InputValidator.validateBonusNumber(input, lotto)
        }
    }

    @Test
    fun `보너스 번호가 정상 입력되면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "17"
            val lotto = listOf(listOf(1,2,3,4,5,6))
            InputValidator.validateBonusNumber(input, lotto)
        }
    }
}