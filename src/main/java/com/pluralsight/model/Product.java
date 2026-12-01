package com.pluralsight.model;

// Abstract parent class for Sandwich, Drink, and Chips
public abstract class Product {

    // Product name cannot be changed after creation
    private final String name;

    // Constructor
    public Product(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Product name cannot be empty."
            );
        }

        this.name = name;
    }

    // Return the product name
    public String getName() {
        return name;
    }

    // Every child class must provide its own price
    public abstract double getPrice();
}