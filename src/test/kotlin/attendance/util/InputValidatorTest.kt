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

    @Test
    fun `등교 시간이 잘못 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "sadsa"
            InputValidator.validateTimeFormat(input, DateManager.now())
        }
    }

    @Test
    fun `시간 형식이 잘못 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "15:32:3"
            InputValidator.validateTimeFormat(input, DateManager.now())
        }
    }

    @Test
    fun `시간이 잘못 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "54:32"
            InputValidator.validateTimeFormat(input, DateManager.now())
        }
    }

    @Test
    fun `분이 잘못 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "13:95"
            InputValidator.validateTimeFormat(input, DateManager.now())
        }
    }

    @Test
    fun `운영시간이 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "21:32"
            InputValidator.validateTimeFormat(input, DateManager.now())
        }

    }

    @Test
    fun `시간이 정상 입력되면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "14:53"
            InputValidator.validateTimeFormat(input, DateManager.now())
        }
    }

    @Test
    fun `날짜가 문자로 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "ds"
            InputValidator.validateDayFormat(input)
        }
    }

    @Test
    fun `날짜가 1~31 범위가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "45"
            InputValidator.validateDayFormat(input)
        }
    }

    @Test
    fun `날짜가 정상 입력되면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "3"
            InputValidator.validateDayFormat(input)
        }
    }
}