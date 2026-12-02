package com.pluralsight.ui;

import com.pluralsight.models.Order;
import com.pluralsight.utils.Input;

public class OrderScreen {

    //!Showing the order total and confirming checkout
    public static void checkout(Order order) {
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

        if (answer.equalsIgnoreCase("yes")) {
            System.out.println("Thank you! Your order has been placed. 🍕");
        } else {
            System.out.println("No problem. Your order has not been placed.");
        }
    }
}
