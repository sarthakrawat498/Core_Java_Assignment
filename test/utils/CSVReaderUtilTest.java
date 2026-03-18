package utils;

import enums.Brand;
import product.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CSV Reader Util Tests")
class CSVReaderUtilTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Read valid Nike CSV file")
    void testReadValidNikeFile() throws IOException {
        File testFile = tempDir.resolve("nike-test.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
            writer.write("2,NIKE,blue,9,SHIRT,1500.00\n");
        }

        List<Product> products = CSVReaderUtil.readNikeLine(testFile);

        assertNotNull(products);
        assertEquals(2, products.size());
        assertEquals(1, products.get(0).getId());
        assertEquals(Brand.NIKE, products.get(0).getBrand());
        assertEquals("red", products.get(0).getColor());
    }

    @Test
    @DisplayName("Read valid Puma CSV file")
    void testReadValidPumaFile() throws IOException {
        File testFile = tempDir.resolve("puma-test.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type\n");
            writer.write("1,PUMA,blue,8,SHIRT\n");
            writer.write("2,PUMA,green,7,SHOE\n");
        }

        List<Product> products = CSVReaderUtil.readPumaLine(testFile);

        assertNotNull(products);
        assertEquals(2, products.size());
        assertEquals(1, products.get(0).getId());
        assertEquals(Brand.PUMA, products.get(0).getBrand());
        assertEquals("blue", products.get(0).getColor());
    }

    @Test
    @DisplayName("Read Nike CSV file without header")
    void testReadNikeFileWithoutHeader() throws IOException {
        File testFile = tempDir.resolve("nike-no-header.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
        }

        List<Product> products = CSVReaderUtil.readNikeLine(testFile);

        assertNotNull(products);
        assertEquals(1, products.size());
    }

    @Test
    @DisplayName("Read Puma CSV file without header")
    void testReadPumaFileWithoutHeader() throws IOException {
        File testFile = tempDir.resolve("puma-no-header.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("1,PUMA,blue,8,SHIRT\n");
        }

        List<Product> products = CSVReaderUtil.readPumaLine(testFile);

        assertNotNull(products);
        assertEquals(1, products.size());
    }

    @Test
    @DisplayName("Read empty Nike CSV file")
    void testReadEmptyNikeFile() throws IOException {
        File testFile = tempDir.resolve("nike-empty.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type,price\n");
        }

        List<Product> products = CSVReaderUtil.readNikeLine(testFile);

        assertNotNull(products);
        assertEquals(0, products.size());
    }

    @Test
    @DisplayName("Read empty Puma CSV file")
    void testReadEmptyPumaFile() throws IOException {
        File testFile = tempDir.resolve("puma-empty.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type\n");
        }

        List<Product> products = CSVReaderUtil.readPumaLine(testFile);

        assertNotNull(products);
        assertEquals(0, products.size());
    }

    @Test
    @DisplayName("Skip invalid lines in Nike CSV")
    void testSkipInvalidLinesInNikeFile() throws IOException {
        File testFile = tempDir.resolve("nike-invalid.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
            writer.write("invalid,line,here\n");
            writer.write("2,NIKE,blue,9,SHIRT,1500.00\n");
        }

        List<Product> products = CSVReaderUtil.readNikeLine(testFile);

        assertNotNull(products);
        assertEquals(2, products.size());
    }

    @Test
    @DisplayName("Skip invalid lines in Puma CSV")
    void testSkipInvalidLinesInPumaFile() throws IOException {
        File testFile = tempDir.resolve("puma-invalid.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type\n");
            writer.write("1,PUMA,blue,8,SHIRT\n");
            writer.write("invalid,line\n");
            writer.write("2,PUMA,green,7,SHOE\n");
        }

        List<Product> products = CSVReaderUtil.readPumaLine(testFile);

        assertNotNull(products);
        assertEquals(2, products.size());
    }

    @Test
    @DisplayName("Handle blank lines in Nike CSV")
    void testHandleBlankLinesInNikeFile() throws IOException {
        File testFile = tempDir.resolve("nike-blanks.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type,price\n");
            writer.write("1,NIKE,red,10,SHOE,1000.50\n");
            writer.write("\n");
            writer.write("2,NIKE,blue,9,SHIRT,1500.00\n");
        }

        List<Product> products = CSVReaderUtil.readNikeLine(testFile);

        assertNotNull(products);
        assertEquals(2, products.size());
    }

    @Test
    @DisplayName("Handle blank lines in Puma CSV")
    void testHandleBlankLinesInPumaFile() throws IOException {
        File testFile = tempDir.resolve("puma-blanks.csv").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("id,brand,color,size,type\n");
            writer.write("1,PUMA,blue,8,SHIRT\n");
            writer.write("\n");
            writer.write("2,PUMA,green,7,SHOE\n");
        }

        List<Product> products = CSVReaderUtil.readPumaLine(testFile);

        assertNotNull(products);
        assertEquals(2, products.size());
    }
}

