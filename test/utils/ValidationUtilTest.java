package utils;

import enums.Brand;
import enums.Type;
import exceptions.InvalidInputException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Validation Util Tests")
class ValidationUtilTest {

    // ========== ID Validation Tests ==========

    @Test
    @DisplayName("Valid ID parsing")
    void testParseValidId() {
        int id = ValidationUtil.parseAndValidateId("123");
        assertEquals(123, id);
    }

    @Test
    @DisplayName("Null ID throws exception")
    void testParseNullId() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.parseAndValidateId(null);
        });
        assertTrue(exception.getMessage().contains("cannot be null"));
    }

    @Test
    @DisplayName("Empty ID throws exception")
    void testParseEmptyId() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.parseAndValidateId("");
        });
        assertTrue(exception.getMessage().contains("cannot be null or empty"));
    }

    @Test
    @DisplayName("Negative ID throws exception")
    void testParseNegativeId() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.parseAndValidateId("-5");
        });
        assertTrue(exception.getMessage().contains("must be greater than 0"));
    }

    @Test
    @DisplayName("Zero ID throws exception")
    void testParseZeroId() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.parseAndValidateId("0");
        });
        assertTrue(exception.getMessage().contains("must be greater than 0"));
    }

    @Test
    @DisplayName("Non-numeric ID throws exception")
    void testParseNonNumericId() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.parseAndValidateId("abc");
        });
        assertTrue(exception.getMessage().contains("must be a valid number"));
    }

    // ========== Brand Validation Tests ==========

    @Test
    @DisplayName("Valid NIKE brand")
    void testValidateNikeBrand() {
        Brand brand = ValidationUtil.validateBrand("NIKE");
        assertEquals(Brand.NIKE, brand);
    }

    @Test
    @DisplayName("Valid PUMA brand")
    void testValidatePumaBrand() {
        Brand brand = ValidationUtil.validateBrand("PUMA");
        assertEquals(Brand.PUMA, brand);
    }

    @Test
    @DisplayName("Lowercase brand name")
    void testValidateLowercaseBrand() {
        Brand brand = ValidationUtil.validateBrand("nike");
        assertEquals(Brand.NIKE, brand);
    }

    @Test
    @DisplayName("Null brand throws exception")
    void testValidateNullBrand() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateBrand(null);
        });
        assertTrue(exception.getMessage().contains("cannot be null"));
    }

    @Test
    @DisplayName("Empty brand throws exception")
    void testValidateEmptyBrand() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateBrand("");
        });
        assertTrue(exception.getMessage().contains("cannot be null or empty"));
    }

    @Test
    @DisplayName("Invalid brand throws exception")
    void testValidateInvalidBrand() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateBrand("ADIDAS");
        });
        assertTrue(exception.getMessage().contains("Invalid brand"));
    }

    // ========== Color Validation Tests ==========

    @Test
    @DisplayName("Valid color")
    void testValidateValidColor() {
        assertDoesNotThrow(() -> ValidationUtil.validateColor("red"));
    }

    @Test
    @DisplayName("Null color throws exception")
    void testValidateNullColor() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateColor(null);
        });
        assertTrue(exception.getMessage().contains("must not be null or empty"));
    }

    @Test
    @DisplayName("Empty color throws exception")
    void testValidateEmptyColor() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateColor("");
        });
        assertTrue(exception.getMessage().contains("must not be null or empty"));
    }

    @Test
    @DisplayName("Color with numbers throws exception")
    void testValidateColorWithNumbers() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateColor("red123");
        });
        assertTrue(exception.getMessage().contains("must contain only alphabetic characters"));
    }

    @Test
    @DisplayName("Color with special characters throws exception")
    void testValidateColorWithSpecialChars() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateColor("red!");
        });
        assertTrue(exception.getMessage().contains("must contain only alphabetic characters"));
    }

    // ========== Size Validation Tests ==========

    @Test
    @DisplayName("Valid size")
    void testValidateValidSize() {
        int size = ValidationUtil.validateSize("10");
        assertEquals(10, size);
    }

    @Test
    @DisplayName("Null size string throws exception")
    void testValidateNullSizeString() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateSize((String) null);
        });
        assertTrue(exception.getMessage().contains("cannot be null or empty"));
    }

    @Test
    @DisplayName("Empty size string throws exception")
    void testValidateEmptySizeString() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateSize("");
        });
        assertTrue(exception.getMessage().contains("cannot be null or empty"));
    }

    // ========== Type Validation Tests ==========

    @Test
    @DisplayName("Valid SHOE type")
    void testValidateShoeType() {
        Type type = ValidationUtil.validateType("SHOE");
        assertEquals(Type.SHOE, type);
    }

    @Test
    @DisplayName("Valid SHIRT type")
    void testValidateShirtType() {
        Type type = ValidationUtil.validateType("SHIRT");
        assertEquals(Type.SHIRT, type);
    }

    @Test
    @DisplayName("Lowercase type")
    void testValidateLowercaseType() {
        Type type = ValidationUtil.validateType("shoe");
        assertEquals(Type.SHOE, type);
    }

    @Test
    @DisplayName("Null type throws exception")
    void testValidateNullType() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateType(null);
        });
        assertTrue(exception.getMessage().contains("cannot be null or empty"));
    }

    @Test
    @DisplayName("Empty type throws exception")
    void testValidateEmptyType() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateType("");
        });
        assertTrue(exception.getMessage().contains("cannot be null or empty"));
    }

    // ========== Price Validation Tests ==========

    @Test
    @DisplayName("Valid price")
    void testValidateValidPrice() {
        double price = ValidationUtil.validatePrice("1000.50");
        assertEquals(1000.50, price);
    }

    @Test
    @DisplayName("Null price string throws exception")
    void testValidateNullPriceString() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validatePrice((String) null);
        });
        assertTrue(exception.getMessage().contains("cannot be null or empty"));
    }

    @Test
    @DisplayName("Empty price string throws exception")
    void testValidateEmptyPriceString() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validatePrice("");
        });
        assertTrue(exception.getMessage().contains("cannot be null or empty"));
    }

    @Test
    @DisplayName("Zero price throws exception")
    void testValidateZeroPrice() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validatePrice(0.0);
        });
        assertTrue(exception.getMessage().contains("cannot be zero"));
    }

    @Test
    @DisplayName("Negative price throws exception")
    void testValidateNegativePrice() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validatePrice(-100.0);
        });
        assertTrue(exception.getMessage().contains("cannot be negative"));
    }

    @Test
    @DisplayName("Price exceeding limit throws exception")
    void testValidatePriceExceedingLimit() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validatePrice(150000.0);
        });
        assertTrue(exception.getMessage().contains("exceeds allowed limit"));
    }

    @Test
    @DisplayName("Non-numeric price string throws exception")
    void testValidateNonNumericPriceString() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validatePrice("abc");
        });
        assertTrue(exception.getMessage().contains("must be a valid number"));
    }

    // ========== CSV Row Validation Tests ==========

    @Test
    @DisplayName("Valid CSV row length")
    void testValidateCsvRowLength() {
        String[] row = {"1", "NIKE", "red", "10", "SHOE", "1000"};
        assertDoesNotThrow(() -> ValidationUtil.validateCsvRowLength(row, 6, "NIKE"));
    }

    @Test
    @DisplayName("Null CSV row throws exception")
    void testValidateNullCsvRow() {
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateCsvRowLength(null, 6, "NIKE");
        });
        assertTrue(exception.getMessage().contains("Invalid CSV format"));
    }

    @Test
    @DisplayName("Invalid CSV row length throws exception")
    void testValidateInvalidCsvRowLength() {
        String[] row = {"1", "NIKE", "red"};
        Exception exception = assertThrows(InvalidInputException.class, () -> {
            ValidationUtil.validateCsvRowLength(row, 6, "NIKE");
        });
        assertTrue(exception.getMessage().contains("Invalid CSV format"));
    }
}

