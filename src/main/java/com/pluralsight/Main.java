package com.pluralsight;

import com.pluralsight.model.Chips;
import com.pluralsight.model.Drink;
import com.pluralsight.model.Product;
import com.pluralsight.model.Sandwich;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Scanner for customer input
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayHomeScreen();
    }

    // Display the home screen
    public static void displayHomeScreen() {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("     Welcome to DELI-cious!");
            System.out.println("================================");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    startNewOrder();
                    break;

                case "0":
                    System.out.println("\nThank you for visiting DELI-cious!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Start a new order
    public static void startNewOrder() {

        // Product is the parent class.
        // We can store Sandwich, Drink and Chips objects in this list.
        ArrayList<Product> products = new ArrayList<>();

        boolean ordering = true;

        while (ordering) {

            System.out.println("\n========== NEW ORDER ==========");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":

                    // Create a sandwich
                    Sandwich sandwich = createSandwich();

                    // Add sandwich to the products list
                    products.add(sandwich);

                    System.out.println("\nSandwich added successfully!");
                    break;

                case "2":

                    // Create a drink and add it to the products list
                    Drink drink = createDrink();
                    products.add(drink);

                    System.out.println("\nDrink added successfully!");
                    break;

                case "3":

                    // Create chips and add them to the products list
                    Chips chips = createChips();
                    products.add(chips);

                    System.out.println("\nChips added successfully!");
                    break;

                case "4":

                    if(checkout(products)) {
                        ordering = false;
                    }
                    break;

                case "0":

                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Create and customize a sandwich
    public static Sandwich createSandwich() {

        Sandwich sandwich = new Sandwich();

        // Select sandwich size
        System.out.println("\n========== SANDWICH SIZE ==========");
        System.out.println("1) 4 inch - $5.50");
        System.out.println("2) 8 inch - $7.00");
        System.out.println("3) 12 inch - $8.50");

        String sizeChoice = getChoice("Choose size: ", 1, 3);

        switch (sizeChoice) {

            case "1":
                sandwich.setSize(4);
                break;

            case "2":
                sandwich.setSize(8);
                break;

            case "3":
                sandwich.setSize(12);
                break;
        }

        // Select bread
        System.out.println("\n========== BREAD ==========");
        System.out.println("1) White");
        System.out.println("2) Wheat");
        System.out.println("3) Rye");
        System.out.println("4) Wrap");

        String breadChoice = getChoice("Choose bread: ", 1, 4);

        switch (breadChoice) {

            case "1":
                sandwich.setBread("White");
                break;

            case "2":
                sandwich.setBread("Wheat");
                break;

            case "3":
                sandwich.setBread("Rye");
                break;

            case "4":
                sandwich.setBread("Wrap");
                break;
        }

        // Ask whether the sandwich should be toasted
        System.out.print("\nWould you like it toasted? (yes/no): ");

        String toastedChoice = scanner.nextLine();

        sandwich.setToasted(toastedChoice.trim().equalsIgnoreCase("yes"));

        // Select meats
        selectMeats(sandwich);

        // Select cheeses
        selectCheeses(sandwich);

        // Select regular toppings
        selectToppings(sandwich);

        // Select sauces
        selectSauces(sandwich);

        // Display the completed sandwich
        System.out.println("\n========== YOUR SANDWICH ==========");
        System.out.println(sandwich);

        return sandwich;
    }

    // Select meats
    public static void selectMeats(Sandwich sandwich) {

        System.out.println("\n========== MEATS ==========");
        System.out.println("1) Steak");
        System.out.println("2) Ham");
        System.out.println("3) Salami");
        System.out.println("4) Roast Beef");
        System.out.println("5) Chicken");
        System.out.println("6) Bacon");
        System.out.println("0) Finish");

        boolean selecting = true;

        while (selecting) {

            String choice = getChoice("Choose meat (0-6): ", 0, 6);

            String meat = "";

            switch (choice) {

                case "1":
                    meat = "Steak";
                    break;

                case "2":
                    meat = "Ham";
                    break;

                case "3":
                    meat = "Salami";
                    break;

                case "4":
                    meat = "Roast Beef";
                    break;

                case "5":
                    meat = "Chicken";
                    break;

                case "6":
                    meat = "Bacon";
                    break;

                case "0":
                    selecting = false;
                    break;
            }

            if (!meat.isEmpty()) {

                sandwich.addMeat(meat);

                System.out.println(meat + " added.");
            }
        }

        // Ask about extra meat portions
        System.out.print("Would you like an extra meat portion? (yes/no): ");

        String extraChoice = scanner.nextLine();

        if (extraChoice.trim().equalsIgnoreCase("yes")) {

            System.out.println("Choose extra meat:");

            String choice = getChoice("Choose meat (1-6): ", 1, 6);

            String[] meats = {
                    "Steak",
                    "Ham",
                    "Salami",
                    "Roast Beef",
                    "Chicken",
                    "Bacon"
            };

            sandwich.addExtraMeat(meats[Integer.parseInt(choice) - 1]);
        }
    }

    // Select cheeses
    public static void selectCheeses(Sandwich sandwich) {

        System.out.println("\n========== CHEESE ==========");
        System.out.println("1) American");
        System.out.println("2) Provolone");
        System.out.println("3) Cheddar");
        System.out.println("4) Swiss");
        System.out.println("0) Finish");

        boolean selecting = true;

        while (selecting) {

            String choice = getChoice("Choose cheese (0-4): ", 0, 4);

            String cheese = "";

            switch (choice) {

                case "1":
                    cheese = "American";
                    break;

                case "2":
                    cheese = "Provolone";
                    break;

                case "3":
                    cheese = "Cheddar";
                    break;

                case "4":
                    cheese = "Swiss";
                    break;

                case "0":
                    selecting = false;
                    break;
            }

            if (!cheese.isEmpty()) {

                sandwich.addCheese(cheese);

                System.out.println(cheese + " added.");
            }
        }

        // Ask about extra cheese
        System.out.print("Would you like extra cheese? (yes/no): ");

        String extraChoice = scanner.nextLine();

        if (extraChoice.trim().equalsIgnoreCase("yes")) {

            System.out.println("Choose extra cheese:");

            String choice = getChoice("Choose cheese (1-4): ", 1, 4);

            String[] cheeses = {
                    "American",
                    "Provolone",
                    "Cheddar",
                    "Swiss"
            };

            sandwich.addExtraCheese(cheeses[Integer.parseInt(choice) - 1]);
        }
    }

    // Select regular toppings
    public static void selectToppings(Sandwich sandwich) {

        System.out.println("\n========== TOPPINGS ==========");
        System.out.println("1) Lettuce");
        System.out.println("2) Peppers");
        System.out.println("3) Onions");
        System.out.println("4) Tomatoes");
        System.out.println("5) Jalapenos");
        System.out.println("6) Cucumbers");
        System.out.println("7) Pickles");
        System.out.println("8) Guacamole");
        System.out.println("9) Mushrooms");
        System.out.println("0) Finish");

        String[] toppings = {
                "Lettuce",
                "Peppers",
                "Onions",
                "Tomatoes",
                "Jalapenos",
                "Cucumbers",
                "Pickles",
                "Guacamole",
                "Mushrooms"
        };

        boolean selecting = true;

        while (selecting) {

            String choice = getChoice("Choose topping (0-9): ", 0, 9);

            if (choice.equals("0")) {

                selecting = false;

            } else {

                String topping = toppings[Integer.parseInt(choice) - 1];

                sandwich.addTopping(topping);

                System.out.println(topping + " added.");
            }
        }
    }

    // Select sauces
    public static void selectSauces(Sandwich sandwich) {

        System.out.println("\n========== SAUCES ==========");
        System.out.println("1) Mayo");
        System.out.println("2) Mustard");
        System.out.println("3) Ketchup");
        System.out.println("4) Italian");
        System.out.println("5) Thousand Island");
        System.out.println("6) Vinaigrette");
        System.out.println("0) Finish");

        String[] sauces = {
                "Mayo",
                "Mustard",
                "Ketchup",
                "Italian",
                "Thousand Island",
                "Vinaigrette"
        };

        boolean selecting = true;

        while (selecting) {

            String choice = getChoice("Choose sauce (0-6): ", 0, 6);

            if (choice.equals("0")) {

                selecting = false;

            } else {

                String sauce = sauces[Integer.parseInt(choice) - 1];

                sandwich.addSauce(sauce);

                System.out.println(sauce + " added.");
            }
        }
    }

    // Create and customize a drink
    public static Drink createDrink() {

        System.out.println("\n========== DRINK SIZE ==========");
        System.out.println("1) Small - $2.00");
        System.out.println("2) Medium - $2.50");
        System.out.println("3) Large - $3.00");

        String sizeChoice = getChoice("Choose drink size: ", 1, 3);

        String size = "";

        switch (sizeChoice) {

            case "1":
                size = "Small";
                break;

            case "2":
                size = "Medium";
                break;

            case "3":
                size = "Large";
                break;
        }

        System.out.println("\n========== DRINK FLAVOR ==========");
        System.out.println("1) Coca-Cola");
        System.out.println("2) Sprite");
        System.out.println("3) Fanta");
        System.out.println("4) Dr Pepper");
        System.out.println("5) Water");

        String flavorChoice = getChoice("Choose drink flavor: ", 1, 5);

        String[] flavors = {
                "Coca-Cola",
                "Sprite",
                "Fanta",
                "Dr Pepper",
                "Water"
        };

        String flavor = flavors[Integer.parseInt(flavorChoice) - 1];

        return new Drink("Drink", size, flavor);
    }

    // Create and customize chips
    public static Chips createChips() {

        System.out.println("\n========== CHIPS ==========");
        System.out.println("1) BBQ");
        System.out.println("2) Sour Cream");
        System.out.println("3) Salt and Vinegar");
        System.out.println("4) Classic");

        String choice = getChoice("Choose chips: ", 1, 4);

        String[] chipTypes = {
                "BBQ",
                "Sour Cream",
                "Salt and Vinegar",
                "Classic"
        };

        String type = chipTypes[Integer.parseInt(choice) - 1];

        return new Chips(type);
    }

    // Display checkout
    public static boolean checkout(ArrayList<Product> products) {

        System.out.println("\n========== CHECKOUT ==========");
        //check if weather the order is empty
        if (products.isEmpty()) {
            System.out.println("Your order is empty.");
            return false;
        }
        // I will check if types of products are in the order
        boolean hasSandwich = false; // checks if the customer add sandwich and initialize ti false because I do not know if checked the order yet.
        boolean hasDrink = false;  // check if the customer add drink
        boolean hasChips = false;  // check if the customer add chips
        // examine every product in the order
        for (Product product : products) {
            if (product instanceof Sandwich) {
                hasSandwich = true;
            } else if (product instanceof Drink) {
                hasDrink = true;
            } else if (product instanceof Chips) {
                hasChips = true;
            }
        }

        // Validate the order
        // If there is no sandwich, the customer must have a drink or chips
        if (!hasSandwich && !(hasDrink || hasChips)) {
            System.out.println("An order without a sandwich must include a drink or chips.");
            return false;
        }
        //calculate the order total

        double total = 0;

        // Display every product in the order
        for (int i = 0; i < products.size(); i++) {

            Product product = products.get(i);

            System.out.println("\nProduct #" + (i + 1));
            System.out.println(product);

            System.out.printf("Price: $%.2f%n", product.getPrice());

            total += product.getPrice();
        }
        //display the final total
        System.out.println("\n================================");
        System.out.printf("Order Total: $%.2f%n", total);
        System.out.println("================================");

        //ask the customer to confirm the order
        System.out.println("\nWould you like to confirm your order? (yes/no): ");
        String confirmation = scanner.nextLine();
        if (confirmation.trim().equalsIgnoreCase("yes")) {
            //save the receipt
            Recieptwriter.saveReceipt(products);
            System.out.println("Thank you for your order!");
            return true;
        } else {
            System.out.println("Order not confirmed.");
            System.out.println("You can make changes to your order.");
            return false;
        }
    }

    // Validate numeric menu choices
    public static String getChoice(String message, int minimum, int maximum) {

        while (true) {

            System.out.print(message);

            String choice = scanner.nextLine();

            try {

                int number = Integer.parseInt(choice);

                if (number >= minimum && number <= maximum) {

                    return choice;
                }

            } catch (NumberFormatException e) {

                // Input was not a number
            }

            System.out.println("Invalid choice. Please try again.");
        }
    }
}

/*
GIT COMMANDS — Run these after testing:

git add src/main/java/com/pluralsight/Main.java
git commit -m "Add chips ordering to the menu"
git push origin main
*/