package com.pluralsight;

import com.pluralsight.model.Sandwich;

public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to DELI-cious Sandwich Shop!");
        Sandwich sandwich = new Sandwich();

        sandwich.setSize(8);
        sandwich.setBread("White");
        sandwich.setToasted(true);

        sandwich.addMeat("Steak");
        sandwich.addExtraMeat("Steak");

        sandwich.addCheese("American");
        sandwich.addTopping("Lettuce");
        sandwich.addSauce("Mayo");

        System.out.println(sandwich);
    }
}
