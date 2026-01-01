package lotto.validator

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
}