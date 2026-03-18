package utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Constants Util Tests")
class ConstantsUtilTest {

    @Test
    @DisplayName("Data directory constant is not null")
    void testDataDirectoryNotNull() {
        assertNotNull(ConstantsUtil.DATA_DIRECTORY);
    }

    @Test
    @DisplayName("Data directory constant has correct value")
    void testDataDirectoryValue() {
        assertEquals("CSV_files", ConstantsUtil.DATA_DIRECTORY);
    }

    @Test
    @DisplayName("CSV extension constant is correct")
    void testCsvExtension() {
        assertEquals(".csv", ConstantsUtil.CSV_EXTENSION);
    }

    @Test
    @DisplayName("Min size constant is correct")
    void testMinSize() {
        assertEquals(3, ConstantsUtil.MIN_SIZE);
    }

    @Test
    @DisplayName("Max size constant is correct")
    void testMaxSize() {
        assertEquals(15, ConstantsUtil.MAX_SIZE);
    }

    @Test
    @DisplayName("File scan interval is correct")
    void testFileScanInterval() {
        assertEquals(30, ConstantsUtil.FILE_SCAN_INTERVAL_SECONDS);
    }

    @Test
    @DisplayName("Thread pool size is correct")
    void testThreadPoolSize() {
        assertEquals(2, ConstantsUtil.THREAD_POOL_SIZE);
    }

    @Test
    @DisplayName("Min size is less than max size")
    void testMinSizeLessThanMaxSize() {
        assertTrue(ConstantsUtil.MIN_SIZE < ConstantsUtil.MAX_SIZE);
    }

    @Test
    @DisplayName("Thread pool size is positive")
    void testThreadPoolSizePositive() {
        assertTrue(ConstantsUtil.THREAD_POOL_SIZE > 0);
    }

    @Test
    @DisplayName("File scan interval is positive")
    void testFileScanIntervalPositive() {
        assertTrue(ConstantsUtil.FILE_SCAN_INTERVAL_SECONDS > 0);
    }
}

