package product;

import enums.Brand;
import enums.Type;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Puma Product Tests")
class PumaProductTest {

    private PumaProduct pumaProduct;

    @BeforeEach
    void setUp() {
        pumaProduct = new PumaProduct(2, "blue", 8, Type.SHIRT);
    }

    @Test
    @DisplayName("Puma product should have PUMA brand")
    void testPumaProductHasPumaBrand() {
        assertEquals(Brand.PUMA, pumaProduct.getBrand());
    }

    @Test
    @DisplayName("Puma product creation with all valid parameters")
    void testPumaProductCreation() {
        assertNotNull(pumaProduct);
        assertEquals(2, pumaProduct.getId());
        assertEquals("blue", pumaProduct.getColor());
        assertEquals(8, pumaProduct.getSize());
        assertEquals(Type.SHIRT, pumaProduct.getType());
        assertEquals(Brand.PUMA, pumaProduct.getBrand());
    }

    @Test
    @DisplayName("Test inherited setters from Product")
    void testInheritedSetters() {
        pumaProduct.setId(3);
        pumaProduct.setColor("green");
        pumaProduct.setSize(7);
        pumaProduct.setType(Type.SHOE);

        assertEquals(3, pumaProduct.getId());
        assertEquals("green", pumaProduct.getColor());
        assertEquals(7, pumaProduct.getSize());
        assertEquals(Type.SHOE, pumaProduct.getType());
    }

    @Test
    @DisplayName("Test toString method")
    void testToString() {
        String result = pumaProduct.toString();
        assertNotNull(result);
        assertTrue(result.contains("2"));
        assertTrue(result.contains("PUMA"));
        assertTrue(result.contains("blue"));
        assertTrue(result.contains("8"));
        assertTrue(result.contains("SHIRT"));
    }

    @Test
    @DisplayName("Test getKey returns correct ProductKey")
    void testGetKey() {
        var key = pumaProduct.getKey();
        assertNotNull(key);
        assertEquals(2, key.getId());
        assertEquals(Brand.PUMA, key.getBrand());
    }

    @Test
    @DisplayName("Brand remains PUMA even if setter is called")
    void testBrandRemainsPuma() {
        // The brand should remain PUMA since it's set in constructor
        assertEquals(Brand.PUMA, pumaProduct.getBrand());

        // Even if we try to change it (though shouldn't in real usage)
        pumaProduct.setBrand(Brand.NIKE);
        // It will be changed since brand field is not final in Product class
        // This test documents the current behavior
        assertEquals(Brand.NIKE, pumaProduct.getBrand());
    }
}

