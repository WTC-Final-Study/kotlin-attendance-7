package attendance.util

import attendance.service.RecordManager
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows

class RecordValidatorTest {

    @Test
    fun `등록되지 않은 닉네임을 입력하면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            RecordManager.loadRecords()
            val input = "조상준"
            RecordValidator.validateNickname(input, RecordManager.getRecords())
        }
    }

    @Test
    fun `등록된 닉네임을 입력하면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            RecordManager.loadRecords()
            val input = "빙티"
            RecordValidator.validateNickname(input, RecordManager.getRecords())
        }
    }
}