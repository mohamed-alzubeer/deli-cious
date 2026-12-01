package com.pluralsight.model;

// Drink inherits from Product
public class Drink extends Product {

    // Drink information
    private String size;
    private String flavor;

    // Constructor
    public Drink(String name, String size, String flavor) {
        super(name);
        setSize(size);
        this.flavor = flavor;
    }

    // Return drink size
    public String getSize() {
        return size;
    }

    // Set drink size
    public void setSize(String size) {

        if (size == null ||
                (!size.equalsIgnoreCase("Small") &&
                        !size.equalsIgnoreCase("Medium") &&
                        !size.equalsIgnoreCase("Large"))) {

            throw new IllegalArgumentException(
                    "Drink size must be Small, Medium, or Large."
            );
        }

        this.size = size;
    }

    // Return drink flavor
    public String getFlavor() {
        return flavor;
    }

    // Set drink flavor
    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    // Calculate drink price
    @Override
    public double getPrice() {

        if (size.equalsIgnoreCase("Small")) {
            return 2.00;

        } else if (size.equalsIgnoreCase("Medium")) {
            return 2.50;

        } else if (size.equalsIgnoreCase("Large")) {
            return 3.00;
        }

        throw new IllegalArgumentException(
                "Invalid drink size: " + size
        );
    }

    // Display drink information
    @Override
    public String toString() {

        return "\n========================================" +
                "\n              DRINK DETAILS" +
                "\n========================================" +
                "\nDrink: " + getName() +
                "\nSize: " + size +
                "\nFlavor: " + flavor +
                "\n========================================";
    }
}