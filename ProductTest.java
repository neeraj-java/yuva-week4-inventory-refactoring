package com.yuva.inventory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    @Test void trimsNameAndStoresValidValues() {
        Product p = new Product(1, " Pen ", 5, 12.5);
        assertEquals("Pen", p.getName());
        assertEquals(5, p.getQuantity());
        assertEquals(12.5, p.getPrice());
    }
    @Test void rejectsInvalidFields() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> new Product(0, "Pen", 1, 2)),
            () -> assertThrows(IllegalArgumentException.class, () -> new Product(1, " ", 1, 2)),
            () -> assertThrows(IllegalArgumentException.class, () -> new Product(1, "Pen", -1, 2)),
            () -> assertThrows(IllegalArgumentException.class, () -> new Product(1, "Pen", 1, -2))
        );
    }
}
