package com.pluralsight.utils;

import com.pluralsight.models.Order;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

//!Saves an order as a receipt file
public class ReceiptWriter {

    //!Saves the order to the receipts folder and returns the file path
    public static Path save(Order order) throws IOException {
        //?The time for the name and the receipt
        LocalDateTime now = LocalDateTime.now();

        //?Make the receipts folder if it is missing
        Path folder = Paths.get("receipts");
        Files.createDirectories(folder);

        //?Name the file with the date and time
        String fileName = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd-HHmmss")) + ".txt";
        Path file = folder.resolve(fileName);

        //?Build the receipt lines
        List<String> lines = new ArrayList<>();
        lines.add("Papa Pizzeria Receipt");
        lines.add(now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        lines.add("");
        lines.addAll(order.getDetails());
        lines.add("");
        lines.add("Total: $" + String.format("%.2f", order.getTotal()));
        lines.add("");
        lines.add("Thank you for ordering from Papa Pizzeria!");

        //?Write the lines to the file
        Files.write(file, lines, StandardCharsets.UTF_8);

        return file;
    }
}
