package product;

import enums.Brand;
import enums.Type;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Nike Product Tests")
class NikeProductTest {

    private NikeProduct nikeProduct;

    @BeforeEach
    void setUp() {
        nikeProduct = new NikeProduct(1, "red", 10, Type.SHOE, 1000.0);
    }

    @Test
    @DisplayName("Nike product should have NIKE brand")
    void testNikeProductHasNikeBrand() {
        assertEquals(Brand.NIKE, nikeProduct.getBrand());
    }

    @Test
    @DisplayName("Nike product creation with all valid parameters")
    void testNikeProductCreation() {
        assertNotNull(nikeProduct);
        assertEquals(1, nikeProduct.getId());
        assertEquals("red", nikeProduct.getColor());
        assertEquals(10, nikeProduct.getSize());
        assertEquals(Type.SHOE, nikeProduct.getType());
        assertEquals(1000.0, nikeProduct.getPrice());
        assertEquals(Brand.NIKE, nikeProduct.getBrand());
    }

    @Test
    @DisplayName("Test price getter and setter")
    void testPriceGetterAndSetter() {
        nikeProduct.setPrice(1500.0);
        assertEquals(1500.0, nikeProduct.getPrice());
    }

    @Test
    @DisplayName("Test inherited setters from Product")
    void testInheritedSetters() {
        nikeProduct.setId(2);
        nikeProduct.setColor("blue");
        nikeProduct.setSize(9);
        nikeProduct.setType(Type.SHIRT);

        assertEquals(2, nikeProduct.getId());
        assertEquals("blue", nikeProduct.getColor());
        assertEquals(9, nikeProduct.getSize());
        assertEquals(Type.SHIRT, nikeProduct.getType());
    }

    @Test
    @DisplayName("Test toString method includes price")
    void testToString() {
        String result = nikeProduct.toString();
        assertNotNull(result);
        assertTrue(result.contains("1"));
        assertTrue(result.contains("NIKE"));
        assertTrue(result.contains("red"));
        assertTrue(result.contains("10"));
        assertTrue(result.contains("SHOE"));
        assertTrue(result.contains("1000.0"));
    }

    @Test
    @DisplayName("Test getKey returns correct ProductKey")
    void testGetKey() {
        var key = nikeProduct.getKey();
        assertNotNull(key);
        assertEquals(1, key.getId());
        assertEquals(Brand.NIKE, key.getBrand());
    }
}

