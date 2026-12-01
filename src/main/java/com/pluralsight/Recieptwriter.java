package com.pluralsight;

import com.pluralsight.model.Product;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

// Responsible for saving customer receipts
public class Recieptwriter {

    // Save the order receipt in a text file
    public static void saveReceipt(ArrayList<Product> products) {

        // Check that the order contains products
        if (products == null || products.isEmpty()) {
            System.out.println("Cannot save an empty receipt.");
            return;
        }

        // Get the current date and time
        LocalDateTime now = LocalDateTime.now();

        // Format the date and time for the filename
        DateTimeFormatter fileFormatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = now.format(fileFormatter) + ".txt";

        // Format the date and time for the receipt
        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Create the receipts folder
        Path receiptFolder = Path.of("receipts");

        try {

            // Create the folder if it does not exist
            Files.createDirectories(receiptFolder);

            // Create the complete file path
            Path receiptFile = receiptFolder.resolve(fileName);

            // Open the file and write the receipt
            try (BufferedWriter writer = Files.newBufferedWriter(
                    receiptFile, StandardCharsets.UTF_8)) {

                writer.write("========================================");
                writer.newLine();
                writer.write("           DELI-cious RECEIPT");
                writer.newLine();
                writer.write("========================================");
                writer.newLine();

                // Write the date and time
                writer.write("Date: " + now.format(dateFormatter));
                writer.newLine();

                writer.write("----------------------------------------");
                writer.newLine();

                double total = 0;

                // Write every product and its price
                for (int i = 0; i < products.size(); i++) {

                    Product product = products.get(i);

                    writer.write("Product #" + (i + 1));
                    writer.newLine();

                    // Write product information
                    writer.write(product.toString());
                    writer.newLine();

                    // Write product price
                    writer.write(
                            String.format(
                                    "Price: $%.2f",
                                    product.getPrice()
                            )
                    );
                    writer.newLine();

                    writer.newLine();

                    // Add product price to the total
                    total += product.getPrice();
                }

                // Write the final order total
                writer.write("----------------------------------------");
                writer.newLine();

                writer.write(
                        String.format("ORDER TOTAL: $%.2f", total)
                );
                writer.newLine();

                writer.write("========================================");
                writer.newLine();
                writer.write("       THANK YOU FOR YOUR ORDER!");
                writer.newLine();
                writer.write("========================================");
            }

            // Confirm that the receipt was saved
            System.out.println("Receipt saved successfully!");
            System.out.println(
                    "Receipt location: " + receiptFolder.resolve(fileName)
            );

        } catch (IOException e) {

            // Display an error if the receipt cannot be saved
            System.out.println("Error saving receipt: " + e.getMessage());
        }
    }
}