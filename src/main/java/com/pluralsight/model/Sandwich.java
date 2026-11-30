package com.pluralsight.model;

import java.util.ArrayList;

// Sandwich inherits from Product
public class Sandwich extends Product {

    // Sandwich information
    private int size;
    private String bread;
    private boolean toasted;

    // Lists to store sandwich selections
    private ArrayList<String> meats;
    private ArrayList<String> extraMeats;

    private ArrayList<String> cheeses;
    private ArrayList<String> extraCheeses;

    private ArrayList<String> toppings;
    private ArrayList<String> sauces;

    // Constructor
    public Sandwich() {

        // Call the Product constructor
        super("Sandwich");

        // Create empty lists
        meats = new ArrayList<>();
        extraMeats = new ArrayList<>();

        cheeses = new ArrayList<>();
        extraCheeses = new ArrayList<>();

        toppings = new ArrayList<>();
        sauces = new ArrayList<>();
    }

    // Set sandwich size
    public void setSize(int size) {

        if (size != 4 && size != 8 && size != 12) {
            throw new IllegalArgumentException(
                    "Sandwich size must be 4, 8, or 12 inches."
            );
        }

        this.size = size;
    }

    // Return sandwich size
    public int getSize() {
        return size;
    }

    // Set bread type
    public void setBread(String bread) {
        this.bread = bread;
    }

    // Return bread type
    public String getBread() {
        return bread;
    }

    // Set toasted option
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    // Check whether sandwich is toasted
    public boolean isToasted() {
        return toasted;
    }

    // Add a regular portion of meat
    public void addMeat(String meat) {
        meats.add(meat);
    }

    // Add an extra portion of meat
    public void addExtraMeat(String meat) {

        // Make sure the meat has a regular portion
        if (!meats.contains(meat)) {
            meats.add(meat);
        }

        // Store the extra portion
        extraMeats.add(meat);
    }

    // Add a regular portion of cheese
    public void addCheese(String cheese) {
        cheeses.add(cheese);
    }

    // Add an extra portion of cheese
    public void addExtraCheese(String cheese) {

        // Make sure the cheese has a regular portion
        if (!cheeses.contains(cheese)) {
            cheeses.add(cheese);
        }

        // Store the extra portion
        extraCheeses.add(cheese);
    }

    // Add regular toppings
    public void addTopping(String topping) {
        toppings.add(topping);
    }

    // Add sauces
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    // Return selected meats
    public ArrayList<String> getMeats() {
        return meats;
    }

    // Return extra meats
    public ArrayList<String> getExtraMeats() {
        return extraMeats;
    }

    // Return selected cheeses
    public ArrayList<String> getCheeses() {
        return cheeses;
    }

    // Return extra cheeses
    public ArrayList<String> getExtraCheeses() {
        return extraCheeses;
    }

    // Return regular toppings
    public ArrayList<String> getToppings() {
        return toppings;
    }

    // Return sauces
    public ArrayList<String> getSauces() {
        return sauces;
    }

    // Calculate sandwich price
    @Override
    public double getPrice() {

        double price;
        double meatPrice;
        double extraMeatPrice;
        double cheesePrice;
        double extraCheesePrice;

        // Determine prices based on sandwich size
        if (size == 4) {

            price = 5.50;
            meatPrice = 1.00;
            extraMeatPrice = 0.50;
            cheesePrice = 0.75;
            extraCheesePrice = 0.30;

        } else if (size == 8) {

            price = 7.00;
            meatPrice = 2.00;
            extraMeatPrice = 1.00;
            cheesePrice = 1.50;
            extraCheesePrice = 0.60;

        } else if (size == 12) {

            price = 8.50;
            meatPrice = 3.00;
            extraMeatPrice = 1.50;
            cheesePrice = 2.25;
            extraCheesePrice = 0.90;

        } else {

            throw new IllegalStateException(
                    "Please select a sandwich size before calculating the price."
            );
        }

        // Add regular meat charges
        price += meats.size() * meatPrice;

        // Add extra meat charges
        price += extraMeats.size() * extraMeatPrice;

        // Add regular cheese charges
        price += cheeses.size() * cheesePrice;

        // Add extra cheese charges
        price += extraCheeses.size() * extraCheesePrice;

        // Regular toppings and sauces are included
        return price;
    }

    // Display sandwich information
    @Override
    public String toString() {

        return "Sandwich" +
                "\nSize: " + size + " inches" +
                "\nBread: " + bread +
                "\nToasted: " + toasted +
                "\nMeats: " + meats +
                "\nExtra Meats: " + extraMeats +
                "\nCheeses: " + cheeses +
                "\nExtra Cheeses: " + extraCheeses +
                "\nToppings: " + toppings +
                "\nSauces: " + sauces +
                "\nPrice: $" + String.format("%.2f", getPrice());
    }
}

/*
GIT COMMANDS — Run these in the terminal after testing:

git add src/main/java/com/pluralsight/model/Sandwich.java

git commit -m "Create complete Sandwich class"

git push origin main
*/