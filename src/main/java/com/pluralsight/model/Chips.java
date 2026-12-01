package com.pluralsight.model;

// Chips inherits from Product
public class Chips extends Product {

    private String type;

    // Constructor
    public Chips(String type) {
        super("Chips");
        this.type = type;
    }

    // Get the chip type
    public String getType() {
        return type;
    }

    // Change the chip type
    public void setType(String type) {
        this.type = type;
    }

    // Chips always cost $1.50
    @Override
    public double getPrice() {
        return 1.50;
    }

    // Display chips information
    @Override
    public String toString() {
        return "Chips: " + type;
    }
}