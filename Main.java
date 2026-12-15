package com.yuva.inventory;

/** Demonstrates the refactored inventory service. */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        InventoryService inventory = new InventoryService();
        inventory.addProduct(new Product(1, "Notebook", 25, 45.0));
        inventory.addProduct(new Product(2, "Pen", 100, 10.0));

        System.out.println("Inventory Management System");
        inventory.getAllProducts().forEach(System.out::println);
    }
}
