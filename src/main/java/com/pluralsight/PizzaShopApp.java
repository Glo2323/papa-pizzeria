package com.pluralsight;

import com.pluralsight.ui.HomeScreen;
import com.pluralsight.ui.PizzaScreen;

//!Starts the app
public class PizzaShopApp {

    //!Shows the welcome and opens the start menu
    public static void main(String[] args) throws InterruptedException {
        //?Show the welcome message
        HomeScreen.displayWelcome();

        //?Open the start menu
        HomeScreen.startNewOrder();


    }
}
