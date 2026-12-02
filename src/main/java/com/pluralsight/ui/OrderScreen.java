package com.pluralsight.ui;

import com.pluralsight.models.Order;
import com.pluralsight.utils.Input;
import com.pluralsight.utils.ReceiptWriter;

import java.io.IOException;
import java.nio.file.Path;

public class OrderScreen {

    //!Showing the order total, confirming checkout, and saving the receipt
    public static boolean checkout(Order order) {
        System.out.println("""
                ===== Your Order =====
                """);

        //?Showing everything in the order
        for (String line : order.getDetails()) {
            System.out.println(line);
        }

        //?Showing the total for everything in the order
        System.out.println();
        System.out.println("Your total is $" + String.format("%.2f", order.getTotal()));

        //?Asking the user to confirm
        System.out.println("Would you like to place this order? (yes/no)");
        String answer = Input.readLine();

        if (!answer.equalsIgnoreCase("yes")) {
            System.out.println("No problem. Your order has not been placed.");
            return false;
        }

        //?Saving the receipt to the receipts folder
        try {
            Path receipt = ReceiptWriter.save(order);
            System.out.println("Your receipt was saved to: " + receipt.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Could not save the receipt: " + e.getMessage());
        }

        System.out.println("Thank you! Your order has been placed. 🍕");
        return true;
    }
}
