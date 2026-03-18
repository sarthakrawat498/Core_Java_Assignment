package enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Brand Enum Tests")
class BrandTest {

    @Test
    @DisplayName("Brand enum has NIKE value")
    void testBrandHasNike() {
        Brand nike = Brand.NIKE;
        assertNotNull(nike);
        assertEquals("NIKE", nike.name());
    }

    @Test
    @DisplayName("Brand enum has PUMA value")
    void testBrandHasPuma() {
        Brand puma = Brand.PUMA;
        assertNotNull(puma);
        assertEquals("PUMA", puma.name());
    }

    @Test
    @DisplayName("Brand enum has exactly 2 values")
    void testBrandHasTwoValues() {
        Brand[] brands = Brand.values();
        assertEquals(2, brands.length);
    }

    @Test
    @DisplayName("Brand valueOf NIKE")
    void testValueOfNike() {
        Brand nike = Brand.valueOf("NIKE");
        assertEquals(Brand.NIKE, nike);
    }

    @Test
    @DisplayName("Brand valueOf PUMA")
    void testValueOfPuma() {
        Brand puma = Brand.valueOf("PUMA");
        assertEquals(Brand.PUMA, puma);
    }

    @Test
    @DisplayName("Brand valueOf invalid throws exception")
    void testValueOfInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            Brand.valueOf("ADIDAS");
        });
    }

    @Test
    @DisplayName("Brand values contain NIKE and PUMA")
    void testBrandValuesContainBoth() {
        Brand[] brands = Brand.values();
        assertTrue(java.util.Arrays.asList(brands).contains(Brand.NIKE));
        assertTrue(java.util.Arrays.asList(brands).contains(Brand.PUMA));
    }

    @Test
    @DisplayName("Brand equality test")
    void testBrandEquality() {
        Brand nike1 = Brand.NIKE;
        Brand nike2 = Brand.valueOf("NIKE");

        assertEquals(nike1, nike2);
        assertSame(nike1, nike2);
    }

    @Test
    @DisplayName("Brand inequality test")
    void testBrandInequality() {
        Brand nike = Brand.NIKE;
        Brand puma = Brand.PUMA;

        assertNotEquals(nike, puma);
    }
}

