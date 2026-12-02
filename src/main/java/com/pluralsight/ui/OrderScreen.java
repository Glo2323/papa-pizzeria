package com.pluralsight.ui;

import com.pluralsight.models.Order;
import com.pluralsight.utils.Input;

public class OrderScreen {

    //!Showing the order total and confirming checkout
    public static void checkout(Order order) {
        System.out.println("""
                ===== Checkout =====
                """);

        //?Showing the total for everything in the order
        System.out.println("Your total is $" + order.getTotal());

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
