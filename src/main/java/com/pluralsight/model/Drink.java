package com.pluralsight.model;

public class Drink extends Product {

    private String size;
    private String flavor;
    //constructor


    public Drink(String name, String size, String flavor) {
        super(name);
        this.size = size;
        this.flavor = flavor;
    }

    //create getters , setters


    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;

    }

    //implement getPrice() method inherited from product


    @Override
    public double getPrice() {
        if (size.equalsIgnoreCase("Small"))
            return 2.00;
        else if (size.equalsIgnoreCase("Medium"))
            return 2.50;
        else if (size.equalsIgnoreCase("Large")){
            return 3.00;
    }else {
        throw new IllegalArgumentException("Invalid drink size: " + size);

    }

}
    //override to string to display drink information


    @Override
    public String toString() {
        return "Drink{" +
                "size='" + size + '\'' +
                ", flavor='" + flavor + '\'' +
                '}';
    }
}
