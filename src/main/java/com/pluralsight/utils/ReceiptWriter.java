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

public class ReceiptWriter {

    //!Saving the order to receipts and returning the file path
    public static Path save(Order order) throws IOException {
        LocalDateTime now = LocalDateTime.now();

        Path folder = Paths.get("receipts");
        Files.createDirectories(folder);

        String fileName = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd-HHmmss")) + ".txt";
        Path file = folder.resolve(fileName);

        //?Building the receipt lines
        List<String> lines = new ArrayList<>();
        lines.add("Papa Pizzeria Receipt");
        lines.add(now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        lines.add("");
        lines.addAll(order.getDetails());
        lines.add("");
        lines.add("Total: $" + String.format("%.2f", order.getTotal()));
        lines.add("");
        lines.add("Thank you for ordering from Papa Pizzeria!");

        Files.write(file, lines, StandardCharsets.UTF_8);

        return file;
    }
}
