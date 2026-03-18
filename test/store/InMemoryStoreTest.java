package store;

import enums.Brand;
import enums.Type;
import product.NikeProduct;
import product.PumaProduct;
import product.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("In-Memory Store Tests")
class InMemoryStoreTest {

    private InMemoryStore store;

    @BeforeEach
    void setUp() {
        store = InMemoryStore.getInstance();
        store.clear();
    }

    @AfterEach
    void tearDown() {
        store.clear();
    }

    @Test
    @DisplayName("Get singleton instance")
    void testGetInstance() {
        InMemoryStore instance1 = InMemoryStore.getInstance();
        InMemoryStore instance2 = InMemoryStore.getInstance();

        assertNotNull(instance1);
        assertNotNull(instance2);
        assertSame(instance1, instance2);
    }

    @Test
    @DisplayName("Add single Nike product")
    void testAddSingleNikeProduct() {
        Product product = new NikeProduct(1, "red", 10, Type.SHOE, 1000.0);

        boolean added = store.addProduct(product);

        assertTrue(added);
        assertEquals(1, store.getProductCount());
    }

    @Test
    @DisplayName("Add single Puma product")
    void testAddSinglePumaProduct() {
        Product product = new PumaProduct(2, "blue", 8, Type.SHIRT);

        boolean added = store.addProduct(product);

        assertTrue(added);
        assertEquals(1, store.getProductCount());
    }

    @Test
    @DisplayName("Add duplicate product returns false")
    void testAddDuplicateProduct() {
        Product product1 = new NikeProduct(1, "red", 10, Type.SHOE, 1000.0);
        Product product2 = new NikeProduct(1, "blue", 9, Type.SHIRT, 1500.0);

        boolean added1 = store.addProduct(product1);
        boolean added2 = store.addProduct(product2);

        assertTrue(added1);
        assertFalse(added2);
        assertEquals(1, store.getProductCount());
    }

    @Test
    @DisplayName("Add null product throws exception")
    void testAddNullProduct() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            store.addProduct(null);
        });

        assertTrue(exception.getMessage().contains("cannot be null"));
    }

    @Test
    @DisplayName("Add multiple products")
    void testAddMultipleProducts() {
        List<Product> products = Arrays.asList(
            new NikeProduct(1, "red", 10, Type.SHOE, 1000.0),
            new PumaProduct(2, "blue", 8, Type.SHIRT),
            new NikeProduct(3, "green", 9, Type.SHOE, 1200.0)
        );

        int addedCount = store.addProducts(products);

        assertEquals(3, addedCount);
        assertEquals(3, store.getProductCount());
    }

    @Test
    @DisplayName("Add products with duplicates")
    void testAddProductsWithDuplicates() {
        List<Product> products = Arrays.asList(
            new NikeProduct(1, "red", 10, Type.SHOE, 1000.0),
            new NikeProduct(1, "blue", 9, Type.SHIRT, 1500.0),
            new PumaProduct(2, "green", 8, Type.SHOE)
        );

        int addedCount = store.addProducts(products);

        assertEquals(2, addedCount);
        assertEquals(2, store.getProductCount());
    }

    @Test
    @DisplayName("Check product exists")
    void testProductExists() {
        Product product = new NikeProduct(1, "red", 10, Type.SHOE, 1000.0);
        store.addProduct(product);

        boolean exists = store.productExists(1, Brand.NIKE);
        boolean notExists = store.productExists(2, Brand.NIKE);

        assertTrue(exists);
        assertFalse(notExists);
    }

    @Test
    @DisplayName("Get all products")
    void testGetAllProducts() {
        Product product1 = new NikeProduct(1, "red", 10, Type.SHOE, 1000.0);
        Product product2 = new PumaProduct(2, "blue", 8, Type.SHIRT);

        store.addProduct(product1);
        store.addProduct(product2);

        List<Product> allProducts = store.getAllProducts();

        assertNotNull(allProducts);
        assertEquals(2, allProducts.size());
    }

    @Test
    @DisplayName("Get product count")
    void testGetProductCount() {
        assertEquals(0, store.getProductCount());

        store.addProduct(new NikeProduct(1, "red", 10, Type.SHOE, 1000.0));
        assertEquals(1, store.getProductCount());

        store.addProduct(new PumaProduct(2, "blue", 8, Type.SHIRT));
        assertEquals(2, store.getProductCount());
    }

    @Test
    @DisplayName("Clear store")
    void testClear() {
        store.addProduct(new NikeProduct(1, "red", 10, Type.SHOE, 1000.0));
        store.addProduct(new PumaProduct(2, "blue", 8, Type.SHIRT));

        assertEquals(2, store.getProductCount());

        store.clear();

        assertEquals(0, store.getProductCount());
    }

    @Test
    @DisplayName("Same ID different brand creates separate entries")
    void testSameIdDifferentBrand() {
        Product nikeProduct = new NikeProduct(1, "red", 10, Type.SHOE, 1000.0);
        Product pumaProduct = new PumaProduct(1, "blue", 8, Type.SHIRT);

        boolean added1 = store.addProduct(nikeProduct);
        boolean added2 = store.addProduct(pumaProduct);

        assertTrue(added1);
        assertTrue(added2);
        assertEquals(2, store.getProductCount());
        assertTrue(store.productExists(1, Brand.NIKE));
        assertTrue(store.productExists(1, Brand.PUMA));
    }
}

