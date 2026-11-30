package com.pluralsight.model1;
//abstract parent class for Sandwich, Drink and Chips and I used abstract because will inherit from parent class
public abstract class Product {

    private final String name;
    //create the contructor
    public Product(String name) {
        this.name = name;

    }

    //return the product name
 public String getName() {
        return name;
 }
 //each child class must provide its own price
    public abstract double getPrice();

}
