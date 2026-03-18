package factory;

import enums.Brand;
import enums.Type;
import product.Product;
import product.NikeProduct;
import product.PumaProduct;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Product Factory Tests")
class ProductFactoryTest {

    @Test
    @DisplayName("Create Nike product with valid price")
    void testCreateNikeProduct() {
        Product product = ProductFactory.createProduct(1, Brand.NIKE, "red", 10, Type.SHOE, 1000.0);

        assertNotNull(product);
        assertTrue(product instanceof NikeProduct);
        assertEquals(Brand.NIKE, product.getBrand());
        assertEquals(1, product.getId());
        assertEquals("red", product.getColor());
        assertEquals(10, product.getSize());
        assertEquals(Type.SHOE, product.getType());
        assertEquals(1000.0, ((NikeProduct) product).getPrice());
    }

    @Test
    @DisplayName("Create Puma product without price")
    void testCreatePumaProduct() {
        Product product = ProductFactory.createProduct(2, Brand.PUMA, "blue", 8, Type.SHIRT, null);

        assertNotNull(product);
        assertTrue(product instanceof PumaProduct);
        assertEquals(Brand.PUMA, product.getBrand());
        assertEquals(2, product.getId());
        assertEquals("blue", product.getColor());
        assertEquals(8, product.getSize());
        assertEquals(Type.SHIRT, product.getType());
    }

    @Test
    @DisplayName("Nike product creation fails without price")
    void testCreateNikeProductWithoutPrice() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct(1, Brand.NIKE, "red", 10, Type.SHOE, null);
        });

        assertTrue(exception.getMessage().contains("Price must be provided for Nike Items"));
    }

    @Test
    @DisplayName("Create multiple Nike products")
    void testCreateMultipleNikeProducts() {
        Product product1 = ProductFactory.createProduct(1, Brand.NIKE, "red", 10, Type.SHOE, 1000.0);
        Product product2 = ProductFactory.createProduct(2, Brand.NIKE, "blue", 9, Type.SHIRT, 1500.0);

        assertNotNull(product1);
        assertNotNull(product2);
        assertNotEquals(product1.getId(), product2.getId());
        assertEquals(Brand.NIKE, product1.getBrand());
        assertEquals(Brand.NIKE, product2.getBrand());
    }

    @Test
    @DisplayName("Create multiple Puma products")
    void testCreateMultiplePumaProducts() {
        Product product1 = ProductFactory.createProduct(1, Brand.PUMA, "green", 7, Type.SHOE, null);
        Product product2 = ProductFactory.createProduct(2, Brand.PUMA, "yellow", 6, Type.SHIRT, null);

        assertNotNull(product1);
        assertNotNull(product2);
        assertNotEquals(product1.getId(), product2.getId());
        assertEquals(Brand.PUMA, product1.getBrand());
        assertEquals(Brand.PUMA, product2.getBrand());
    }

    @Test
    @DisplayName("Factory creates correct product types")
    void testFactoryCreatesCorrectTypes() {
        Product nikeProduct = ProductFactory.createProduct(1, Brand.NIKE, "red", 10, Type.SHOE, 1000.0);
        Product pumaProduct = ProductFactory.createProduct(2, Brand.PUMA, "blue", 8, Type.SHIRT, null);

        assertTrue(nikeProduct instanceof NikeProduct);
        assertTrue(pumaProduct instanceof PumaProduct);
        assertFalse(nikeProduct instanceof PumaProduct);
        assertFalse(pumaProduct instanceof NikeProduct);
    }
}

