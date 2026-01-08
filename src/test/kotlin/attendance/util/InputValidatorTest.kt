package attendance.util

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows

class InputValidatorTest {

    @Test
    fun `q가 아닌 문자가 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "d"
            InputValidator.validateFeature(input)
        }
    }

    @Test
    fun `1-4가 아닌 숫자가 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "5"
            InputValidator.validateFeature(input)
        }
    }

    @Test
    fun `기능을 제대로 입력하면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "3"
            InputValidator.validateFeature(input)
        }
    }

    @Test
    fun `종료가 입력되면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "q"
            InputValidator.validateFeature(input)
        }
    }
}