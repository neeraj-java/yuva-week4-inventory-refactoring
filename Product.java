package com.yuva.inventory;

/** Immutable product model: a product is replaced rather than partially mutated. */
public final class Product {
    private final int id;
    private final String name;
    private final int quantity;
    private final double price;

    public Product(int id, String name, int quantity, double price) {
        if (id <= 0) throw new IllegalArgumentException("Product ID must be positive");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Product name is required");
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        if (!Double.isFinite(price) || price < 0) throw new IllegalArgumentException("Price must be zero or greater");
        this.id = id;
        this.name = name.trim();
        this.quantity = quantity;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', quantity=" + quantity + ", price=" + price + "}";
    }
}
