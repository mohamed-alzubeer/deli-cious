package com.pluralsight.model;

// Chips inherits from Product
public class Chips extends Product {

    // Store the chip type
    private String type;

    // Constructor
    public Chips(String type) {
        super("Chips");
        setType(type);
    }

    // Get the chip type
    public String getType() {
        return type;
    }

    // Set the chip type
    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Chip type cannot be empty."
            );
        }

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
        return "\n========================================" +
                "\n              CHIPS DETAILS" +
                "\n========================================" +
                "\nProduct: " + getName() +
                "\nType: " + type +
                "\nPrice: $" + String.format("%.2f", getPrice()) +
                "\n========================================";
    }
}