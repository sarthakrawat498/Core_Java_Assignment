package services;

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

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("File Processor Service Tests")
class FileProcessorServiceTest {

    @TempDir
    Path tempDir;

    private FileProcessorService service;
    private InMemoryStore store;

    @BeforeEach
    void setUp() {
        service = new FileProcessorService();
        store = InMemoryStore.getInstance();
        store.clear();
    }

    @AfterEach
    void tearDown() {
        store.clear();
    }

    @Test
    @DisplayName("Process valid Nike CSV file")
    void testProcessValidNikeFile() throws IOException {
        File testFile = tempDir.resolve("nike-1.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
            writer.write("2,NIKE,blue,9,SHIRT,1500.00\n");
        }

        int addedCount = service.processNikeFile(testFile);

        assertEquals(2, addedCount);
        assertEquals(2, store.getProductCount());
    }

    @Test
    @DisplayName("Process valid Puma CSV file")
    void testProcessValidPumaFile() throws IOException {
        File testFile = tempDir.resolve("puma-1.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type\n");
            writer.write("1,PUMA,blue,8,SHIRT\n");
            writer.write("2,PUMA,green,7,SHOE\n");
        }

        int addedCount = service.processPumaFile(testFile);

        assertEquals(2, addedCount);
        assertEquals(2, store.getProductCount());
    }

    @Test
    @DisplayName("Process file by brand - Nike")
    void testProcessFileByBrandNike() throws IOException {
        File testFile = tempDir.resolve("nike-2.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
        }

        int addedCount = service.processFile(testFile, Brand.NIKE);

        assertEquals(1, addedCount);
        assertEquals(1, store.getProductCount());
    }

    @Test
    @DisplayName("Process file by brand - Puma")
    void testProcessFileByBrandPuma() throws IOException {
        File testFile = tempDir.resolve("puma-2.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type\n");
            writer.write("1,PUMA,blue,8,SHIRT\n");
        }

        int addedCount = service.processFile(testFile, Brand.PUMA);

        assertEquals(1, addedCount);
        assertEquals(1, store.getProductCount());
    }

    @Test
    @DisplayName("Process empty Nike file")
    void testProcessEmptyNikeFile() throws IOException {
        File testFile = tempDir.resolve("nike-empty.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type,price\n");
        }

        int addedCount = service.processNikeFile(testFile);

        assertEquals(0, addedCount);
        assertEquals(0, store.getProductCount());
    }

    @Test
    @DisplayName("Process empty Puma file")
    void testProcessEmptyPumaFile() throws IOException {
        File testFile = tempDir.resolve("puma-empty.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type\n");
        }

        int addedCount = service.processPumaFile(testFile);

        assertEquals(0, addedCount);
        assertEquals(0, store.getProductCount());
    }

    @Test
    @DisplayName("Process Nike file with duplicates")
    void testProcessNikeFileWithDuplicates() throws IOException {
        File testFile = tempDir.resolve("nike-duplicates.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
            writer.write("1,NIKE,blue,9,SHIRT,1500.00\n");
            writer.write("2,NIKE,green,8,SHOE,1200.00\n");
        }

        int addedCount = service.processNikeFile(testFile);

        assertEquals(2, addedCount);
        assertEquals(2, store.getProductCount());
    }

    @Test
    @DisplayName("Process Puma file with duplicates")
    void testProcessPumaFileWithDuplicates() throws IOException {
        File testFile = tempDir.resolve("puma-duplicates.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type\n");
            writer.write("1,PUMA,blue,8,SHIRT\n");
            writer.write("1,PUMA,green,7,SHOE\n");
            writer.write("2,PUMA,yellow,9,SHIRT\n");
        }

        int addedCount = service.processPumaFile(testFile);

        assertEquals(2, addedCount);
        assertEquals(2, store.getProductCount());
    }

    @Test
    @DisplayName("Process non-existent file returns zero")
    void testProcessNonExistentFile() {
        File nonExistentFile = new File("non-existent-file.csv");

        int nikeCount = service.processNikeFile(nonExistentFile);
        int pumaCount = service.processPumaFile(nonExistentFile);

        assertEquals(0, nikeCount);
        assertEquals(0, pumaCount);
    }
}

