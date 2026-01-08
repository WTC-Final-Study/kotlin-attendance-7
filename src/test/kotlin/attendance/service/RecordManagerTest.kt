package attendance.service

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RecordManagerTest {

    @Test
    fun `파일 기록 저장`() {
        RecordManager.loadRecords()
        println(RecordManager.getRecords())
    }
}