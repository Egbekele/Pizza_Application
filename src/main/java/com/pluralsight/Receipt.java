package com.pluralsight;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {
    private static final String FOLDER = "receipts";
    private static final DateTimeFormatter FILE_NAME = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter PRINTED = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

    // RETURNING THE file name
    public String saveReceipt(Order order) {
        new File(FOLDER).mkdirs(); // creates the folder the first time
        LocalDateTime placedAt = LocalDateTime.now(); // the moment the customer confirms
        String fileName = placedAt.format(FILE_NAME) + ".txt";

        try (FileWriter writer = new FileWriter(FOLDER + "/" + fileName)) {
            writer.write("===== PIZZA-licious =====\n");
            writer.write("Order placed: " + placedAt.format(PRINTED) + "\n\n");
            writer.write(order.getDetails() + "\n");
            return fileName;
        } catch (IOException e) {
            System.out.println("Could not save receipt: " + e.getMessage());
            return null;
        }
    }
}
