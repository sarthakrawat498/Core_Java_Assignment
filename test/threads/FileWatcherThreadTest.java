package threads;

import enums.Brand;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;
import store.InMemoryStore;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("File Watcher Thread Tests")
class FileWatcherThreadTest {

    @TempDir
    Path tempDir;

    private Set<String> processedFiles;
    private InMemoryStore store;

    @BeforeEach
    void setUp() {
        processedFiles = ConcurrentHashMap.newKeySet();
        store = InMemoryStore.getInstance();
        store.clear();
    }

    @AfterEach
    void tearDown() {
        store.clear();
    }

    @Test
    @DisplayName("FileWatcherThread creation for Nike brand")
    void testCreateNikeWatcher() {
        FileWatcherThread watcher = new FileWatcherThread(
            Brand.NIKE,
            tempDir.toString(),
            processedFiles
        );

        assertNotNull(watcher);
        assertEquals(Brand.NIKE, watcher.getBrand());
    }

    @Test
    @DisplayName("FileWatcherThread creation for Puma brand")
    void testCreatePumaWatcher() {
        FileWatcherThread watcher = new FileWatcherThread(
            Brand.PUMA,
            tempDir.toString(),
            processedFiles
        );

        assertNotNull(watcher);
        assertEquals(Brand.PUMA, watcher.getBrand());
    }

    @Test
    @DisplayName("Run watcher with no files in directory")
    void testRunWatcherWithNoFiles() {
        FileWatcherThread watcher = new FileWatcherThread(
            Brand.NIKE,
            tempDir.toString(),
            processedFiles
        );

        assertDoesNotThrow(() -> watcher.run());
        assertEquals(0, processedFiles.size());
    }

    @Test
    @DisplayName("Run Nike watcher detects Nike CSV file")
    void testRunNikeWatcherDetectsFile() throws IOException {
        File nikeFile = tempDir.resolve("nike-1.csv").toFile();
        try (FileWriter writer = new FileWriter(nikeFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
        }

        FileWatcherThread watcher = new FileWatcherThread(
            Brand.NIKE,
            tempDir.toString(),
            processedFiles
        );

        watcher.run();

        assertTrue(processedFiles.contains("nike-1.csv"));
        assertTrue(store.getProductCount() > 0);
    }

    @Test
    @DisplayName("Run Puma watcher detects Puma CSV file")
    void testRunPumaWatcherDetectsFile() throws IOException {
        File pumaFile = tempDir.resolve("puma-1.csv").toFile();
        try (FileWriter writer = new FileWriter(pumaFile)) {
            writer.write("id,brand,color,size,type\n");
            writer.write("1,PUMA,blue,8,SHIRT\n");
        }

        FileWatcherThread watcher = new FileWatcherThread(
            Brand.PUMA,
            tempDir.toString(),
            processedFiles
        );

        watcher.run();

        assertTrue(processedFiles.contains("puma-1.csv"));
        assertTrue(store.getProductCount() > 0);
    }

    @Test
    @DisplayName("Nike watcher ignores Puma files")
    void testNikeWatcherIgnoresPumaFiles() throws IOException {
        File pumaFile = tempDir.resolve("puma-1.csv").toFile();
        try (FileWriter writer = new FileWriter(pumaFile)) {
            writer.write("id,brand,color,size,type\n");
            writer.write("1,PUMA,blue,8,SHIRT\n");
        }

        FileWatcherThread nikeWatcher = new FileWatcherThread(
            Brand.NIKE,
            tempDir.toString(),
            processedFiles
        );

        nikeWatcher.run();

        assertFalse(processedFiles.contains("puma-1.csv"));
    }

    @Test
    @DisplayName("Puma watcher ignores Nike files")
    void testPumaWatcherIgnoresNikeFiles() throws IOException {
        File nikeFile = tempDir.resolve("nike-1.csv").toFile();
        try (FileWriter writer = new FileWriter(nikeFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
        }

        FileWatcherThread pumaWatcher = new FileWatcherThread(
            Brand.PUMA,
            tempDir.toString(),
            processedFiles
        );

        pumaWatcher.run();

        assertFalse(processedFiles.contains("nike-1.csv"));
    }

    @Test
    @DisplayName("Watcher doesn't process same file twice")
    void testWatcherDoesNotProcessSameFileTwice() throws IOException {
        File nikeFile = tempDir.resolve("nike-1.csv").toFile();
        try (FileWriter writer = new FileWriter(nikeFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
        }

        FileWatcherThread watcher = new FileWatcherThread(
            Brand.NIKE,
            tempDir.toString(),
            processedFiles
        );

        // First run
        watcher.run();
        int firstCount = store.getProductCount();

        // Second run - should not add more products
        watcher.run();
        int secondCount = store.getProductCount();

        assertEquals(firstCount, secondCount);
        assertEquals(1, processedFiles.size());
    }

    @Test
    @DisplayName("Watcher with non-existent directory")
    void testWatcherWithNonExistentDirectory() {
        FileWatcherThread watcher = new FileWatcherThread(
            Brand.NIKE,
            "non-existent-directory",
            processedFiles
        );

        assertDoesNotThrow(() -> watcher.run());
    }

    @Test
    @DisplayName("Multiple watchers share processed files set")
    void testMultipleWatchersShareProcessedFilesSet() throws IOException {
        File nikeFile = tempDir.resolve("nike-1.csv").toFile();
        try (FileWriter writer = new FileWriter(nikeFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
        }

        FileWatcherThread watcher1 = new FileWatcherThread(
            Brand.NIKE,
            tempDir.toString(),
            processedFiles
        );

        FileWatcherThread watcher2 = new FileWatcherThread(
            Brand.NIKE,
            tempDir.toString(),
            processedFiles
        );

        watcher1.run();
        watcher2.run();

        assertEquals(1, processedFiles.size());
    }
}

