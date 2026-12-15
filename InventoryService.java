package com.yuva.inventory;

import java.util.*;

/**
 * Inventory operations. HashMap provides average O(1) lookup, insertion and removal.
 * The service returns defensive, read-only snapshots rather than its internal map.
 */
public final class InventoryService {
    private final Map<Integer, Product> products = new HashMap<>();

    public Product addProduct(Product product) {
        Objects.requireNonNull(product, "Product cannot be null");
        if (products.putIfAbsent(product.getId(), product) != null) {
            throw new IllegalArgumentException("Product ID already exists: " + product.getId());
        }
        return product;
    }

    public Product getProduct(int id) {
        Product product = products.get(id);
        if (product == null) throw new NoSuchElementException("Product not found: " + id);
        return product;
    }

    public List<Product> getAllProducts() {
        return Collections.unmodifiableList(new ArrayList<>(products.values()));
    }

    public Product updateProduct(int id, String name, int quantity, double price) {
        getProduct(id); // Fail clearly when the ID does not exist.
        Product replacement = new Product(id, name, quantity, price); // Validate before storing.
        products.put(id, replacement);
        return replacement;
    }

    public boolean deleteProduct(int id) {
        if (products.remove(id) == null) throw new NoSuchElementException("Product not found: " + id);
        return true;
    }

    public int getProductCount() { return products.size(); }
}
