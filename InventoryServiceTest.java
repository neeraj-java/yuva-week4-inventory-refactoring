package com.yuva.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class InventoryServiceTest {
    private InventoryService inventory;

    @BeforeEach void setUp() {
        inventory = new InventoryService();
        inventory.addProduct(new Product(1, "Notebook", 10, 40.0));
    }

    @Test void addsAndFindsProduct() {
        inventory.addProduct(new Product(2, "Pen", 20, 5.0));
        assertEquals("Pen", inventory.getProduct(2).getName());
        assertEquals(2, inventory.getProductCount());
    }
    @Test void rejectsDuplicateAndNullProduct() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> inventory.addProduct(new Product(1, "Pen", 2, 3))),
            () -> assertThrows(NullPointerException.class, () -> inventory.addProduct(null))
        );
        assertEquals(1, inventory.getProductCount());
    }
    @Test void listsProductsAsReadOnlySnapshot() {
        var snapshot = inventory.getAllProducts();
        assertEquals(1, snapshot.size());
        assertThrows(UnsupportedOperationException.class, snapshot::clear);
    }
    @Test void updatesByReplacingImmutableProduct() {
        Product updated = inventory.updateProduct(1, "Large Notebook", 15, 55.0);
        assertEquals("Large Notebook", inventory.getProduct(1).getName());
        assertEquals(15, updated.getQuantity());
        assertEquals(55.0, updated.getPrice());
    }
    @Test void invalidUpdateLeavesOriginalProductUnchanged() {
        assertThrows(IllegalArgumentException.class, () -> inventory.updateProduct(1, "Changed", -2, 50));
        assertEquals("Notebook", inventory.getProduct(1).getName());
        assertEquals(10, inventory.getProduct(1).getQuantity());
    }
    @Test void missingReadUpdateAndDeleteFailClearly() {
        assertAll(
            () -> assertThrows(NoSuchElementException.class, () -> inventory.getProduct(90)),
            () -> assertThrows(NoSuchElementException.class, () -> inventory.updateProduct(90, "Pen", 1, 2)),
            () -> assertThrows(NoSuchElementException.class, () -> inventory.deleteProduct(90))
        );
    }
    @Test void deletesExistingProduct() {
        assertTrue(inventory.deleteProduct(1));
        assertEquals(0, inventory.getProductCount());
    }
}
