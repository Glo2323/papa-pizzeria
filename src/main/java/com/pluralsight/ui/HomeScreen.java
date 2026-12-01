package com.pluralsight.ui;

import com.pluralsight.models.Order;

public class HomeScreen {

    private final String shopName = "Papa's Pizzeria";
    private Order currentOrder;


    public void displayWelcome(){
        System.out.println("🍕 Welcome to Papa-Pizzeria! 🍕");
        System.out.println("Home of the freshest pizzas in town.");
        System.out.println("We're happy to serve you!");

    }

    public void startNewOrder(){

    }
}
