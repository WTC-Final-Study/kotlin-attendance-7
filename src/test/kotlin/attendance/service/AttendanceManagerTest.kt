package attendance.service

import attendance.model.Attendance
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.time.LocalDateTime

class AttendanceManagerTest {

    @Test
    fun `출석 기록 파일을 정상적으로 읽는다`() {
        AttendanceManager.loadFile()
        val except1 = Attendance("쿠키", LocalDateTime.of(2024,12,13,10,8))
        val except2 = Attendance("빙봉", LocalDateTime.of(2024,12,12,11,11))
        val exceptList = listOf(except1, except2)

        assertThat(AttendanceManager.attendance)
            .contains(exceptList[0], exceptList[1])
    }
}