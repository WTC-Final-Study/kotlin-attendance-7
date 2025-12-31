package attendance.service

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows

class DateManagerTest {

    @Test
    fun `운영시간이 아니면 예외가 발생한다`() {
        val time = "23:11"
        assertThrows<IllegalArgumentException> {
            DateManager.checkAttendanceTime(time)
        }
    }

    @Test
    fun `운영시간이면 예외가 발생하지 않는다`() {
        val time = "12:00"
        assertDoesNotThrow {
            DateManager.checkAttendanceTime(time)
        }
    }
}