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

}