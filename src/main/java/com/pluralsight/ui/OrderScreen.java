package com.pluralsight.ui;

import com.pluralsight.models.Order;
import com.pluralsight.utils.Input;
import com.pluralsight.utils.ReceiptWriter;

import java.io.IOException;
import java.nio.file.Path;

//!The checkout screen
public class OrderScreen {

    //!Shows the order, asks to confirm, and saves the receipt. Returns true if placed
    public static boolean checkout(Order order) {
        //?The heading
        System.out.println("""
                ===== Your Order =====
                """);

        //?Show each line of the order
        for (String line : order.getDetails()) {
            System.out.println(line);
        }

        //?Show the total
        System.out.println();
        System.out.println("Your total is $" + String.format("%.2f", order.getTotal()));

        //*Ask to confirm
        System.out.println("Would you like to place this order? (yes/no)");
        String answer = Input.readLine();

        //?If not yes, stop here
        if (!answer.equalsIgnoreCase("yes")) {
            System.out.println("No problem. Your order has not been placed.");
            return false;
        }

        //?Save the receipt
        try {
            Path receipt = ReceiptWriter.save(order);
            System.out.println("Your receipt was saved to: " + receipt.toAbsolutePath());
        } catch (IOException e) {
            //?Show the error if the receipt could not be saved
            System.out.println("Could not save the receipt: " + e.getMessage());
        }

        System.out.println("Thank you! Your order has been placed. 🍕");
        return true;
    }
}
