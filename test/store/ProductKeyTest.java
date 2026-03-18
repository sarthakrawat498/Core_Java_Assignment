package store;

import enums.Brand;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Product Key Tests")
class ProductKeyTest {

    @Test
    @DisplayName("ProductKey creation with valid parameters")
    void testProductKeyCreation() {
        ProductKey key = new ProductKey(1, Brand.NIKE);

        assertNotNull(key);
        assertEquals(1, key.getId());
        assertEquals(Brand.NIKE, key.getBrand());
    }

    @Test
    @DisplayName("Test equals method with same values")
    void testEqualsWithSameValues() {
        ProductKey key1 = new ProductKey(1, Brand.NIKE);
        ProductKey key2 = new ProductKey(1, Brand.NIKE);

        assertEquals(key1, key2);
    }

    @Test
    @DisplayName("Test equals method with different ids")
    void testEqualsWithDifferentIds() {
        ProductKey key1 = new ProductKey(1, Brand.NIKE);
        ProductKey key2 = new ProductKey(2, Brand.NIKE);

        assertNotEquals(key1, key2);
    }

    @Test
    @DisplayName("Test equals method with different brands")
    void testEqualsWithDifferentBrands() {
        ProductKey key1 = new ProductKey(1, Brand.NIKE);
        ProductKey key2 = new ProductKey(1, Brand.PUMA);

        assertNotEquals(key1, key2);
    }

    @Test
    @DisplayName("Test equals method with same object")
    void testEqualsWithSameObject() {
        ProductKey key = new ProductKey(1, Brand.NIKE);

        assertEquals(key, key);
    }

    @Test
    @DisplayName("Test equals method with null")
    void testEqualsWithNull() {
        ProductKey key = new ProductKey(1, Brand.NIKE);

        assertNotEquals(key, null);
    }

    @Test
    @DisplayName("Test equals method with different type")
    void testEqualsWithDifferentType() {
        ProductKey key = new ProductKey(1, Brand.NIKE);
        String notAKey = "Not a ProductKey";

        assertNotEquals(key, notAKey);
    }

    @Test
    @DisplayName("Test hashCode consistency")
    void testHashCodeConsistency() {
        ProductKey key = new ProductKey(1, Brand.NIKE);

        int hashCode1 = key.hashCode();
        int hashCode2 = key.hashCode();

        assertEquals(hashCode1, hashCode2);
    }

    @Test
    @DisplayName("Test hashCode equality for equal objects")
    void testHashCodeEqualityForEqualObjects() {
        ProductKey key1 = new ProductKey(1, Brand.NIKE);
        ProductKey key2 = new ProductKey(1, Brand.NIKE);

        assertEquals(key1.hashCode(), key2.hashCode());
    }

    @Test
    @DisplayName("Test hashCode difference for different objects")
    void testHashCodeDifferenceForDifferentObjects() {
        ProductKey key1 = new ProductKey(1, Brand.NIKE);
        ProductKey key2 = new ProductKey(2, Brand.PUMA);

        assertNotEquals(key1.hashCode(), key2.hashCode());
    }

    @Test
    @DisplayName("Test toString contains id and brand")
    void testToString() {
        ProductKey key = new ProductKey(1, Brand.NIKE);
        String result = key.toString();

        assertNotNull(result);
        assertTrue(result.contains("1"));
        assertTrue(result.contains("NIKE"));
    }

    @Test
    @DisplayName("Test ProductKey with PUMA brand")
    void testProductKeyWithPumaBrand() {
        ProductKey key = new ProductKey(5, Brand.PUMA);

        assertEquals(5, key.getId());
        assertEquals(Brand.PUMA, key.getBrand());
    }
}

