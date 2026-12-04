package com.pluralsight;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {
    private static final String FOLDER = "receipts";
    // formats the receipt file based on time.
    private static final DateTimeFormatter FILE_NAME = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter PRINTED = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

    //  Returning file name
    public String saveReceipt(Order order) {
        // creates the folder
        new File(FOLDER).mkdirs();

        // when the customer confirm their order
        LocalDateTime placedAt = LocalDateTime.now();
        String fileName = placedAt.format(FILE_NAME) + ".txt";

        // The layout should look like
        try (FileWriter writer = new FileWriter(FOLDER + "/" + fileName)) {
            writer.write("==========  PIZZA-licious ==========\n");
            writer.write("Order placed: " + placedAt.format(PRINTED) + "\n\n");
            writer.write(order.getDetails() + "\n");
            return fileName;
        } catch (IOException e) {
            System.out.println("Could not save receipt: " + e.getMessage());
            return null;
        }
    }
}
