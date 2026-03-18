package enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Type Enum Tests")
class TypeTest {

    @Test
    @DisplayName("Type enum has SHIRT value")
    void testTypeHasShirt() {
        Type shirt = Type.SHIRT;
        assertNotNull(shirt);
        assertEquals("SHIRT", shirt.name());
    }

    @Test
    @DisplayName("Type enum has SHOE value")
    void testTypeHasShoe() {
        Type shoe = Type.SHOE;
        assertNotNull(shoe);
        assertEquals("SHOE", shoe.name());
    }

    @Test
    @DisplayName("Type enum has exactly 2 values")
    void testTypeHasTwoValues() {
        Type[] types = Type.values();
        assertEquals(2, types.length);
    }

    @Test
    @DisplayName("Type valueOf SHIRT")
    void testValueOfShirt() {
        Type shirt = Type.valueOf("SHIRT");
        assertEquals(Type.SHIRT, shirt);
    }

    @Test
    @DisplayName("Type valueOf SHOE")
    void testValueOfShoe() {
        Type shoe = Type.valueOf("SHOE");
        assertEquals(Type.SHOE, shoe);
    }

    @Test
    @DisplayName("Type valueOf invalid throws exception")
    void testValueOfInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            Type.valueOf("PANTS");
        });
    }

    @Test
    @DisplayName("Type values contain SHIRT and SHOE")
    void testTypeValuesContainBoth() {
        Type[] types = Type.values();
        assertTrue(java.util.Arrays.asList(types).contains(Type.SHIRT));
        assertTrue(java.util.Arrays.asList(types).contains(Type.SHOE));
    }

    @Test
    @DisplayName("Type equality test")
    void testTypeEquality() {
        Type shoe1 = Type.SHOE;
        Type shoe2 = Type.valueOf("SHOE");

        assertEquals(shoe1, shoe2);
        assertSame(shoe1, shoe2);
    }

    @Test
    @DisplayName("Type inequality test")
    void testTypeInequality() {
        Type shirt = Type.SHIRT;
        Type shoe = Type.SHOE;

        assertNotEquals(shirt, shoe);
    }
}

