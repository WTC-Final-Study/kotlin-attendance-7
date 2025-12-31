package attendance.validator

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows

class InputValidatorTest {

    @Test
    fun `시간을 틀린 형식으로 입력하면 예외가 발생한다`() {
        val time = "55:55"
        assertThrows<IllegalArgumentException> {
            InputValidator.timeFormatValidator(time)
        }
    }

    @Test
    fun `시간을 정상적으로 입력하면 예외가 발생하지 않는다`() {
        val time = "10:10"
        assertDoesNotThrow {
            InputValidator.timeFormatValidator(time)
        }
    }
}