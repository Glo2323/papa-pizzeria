package com.pluralsight.ui;

import com.pluralsight.models.Cheese;
import com.pluralsight.models.Sauce;
import com.pluralsight.utils.Input;

//!Asks the questions about the pizza: size, crust, cheese, and sauce
public class PizzaScreen {
    //?The cheese picked for this pizza
    private static Cheese selectedCheese;
    //?The sauce picked for this pizza
    private static Sauce selectedSauce;

    //?Sizes in inches, in menu order
    private static final int[] SIZES = {10, 12, 14};
    //?Crusts, in menu order
    private static final String[] CRUSTS = {"Parmesan Stuffed Crust", "Hand Tossed", "Thin Crust"};
    //?Cheeses, in menu order
    private static final String[] CHEESES = {"Mozzarella", "Cheddar", "Parmesan", "Provolone"};
    //?Sauces, in menu order
    private static final String[] SAUCES = {"Marinara", "Alfredo", "BBQ", "Buffalo", "Garlic Parmesan"};

    //!Asks for the pizza size and returns it
    public static int pizzaSize() {
        //*Show the sizes and get the choice
        Input.printMenu("What size pizza would you like?", "10\"", "12\"", "14\"");
        int choice = Input.readChoice(1, SIZES.length);
        return SIZES[choice - 1];
    }

    //!Asks for the crust and returns it
    public static String typeOfCrust() {
        //*Show the crusts and get the choice
        Input.printMenu("What type of crust would you like?", CRUSTS);
        int choice = Input.readChoice(1, CRUSTS.length);
        return CRUSTS[choice - 1];
    }

    //*Asking the user what type of cheese they want
    public static Cheese cheese() {
        //*Show the cheeses and get the choice
        Input.printMenu("What type of cheese would you like?", CHEESES);
        System.out.println("(Mozzarella is free)");
        int choice = Input.readChoice(1, CHEESES.length);
        String cheese = CHEESES[choice - 1];

        //*Ask about extra
        System.out.println("Would you like extra " + cheese + "? (yes/no)");
        String extra = Input.readLine();

        //?Save the cheese
        selectedCheese = new Cheese(cheese, extra.equalsIgnoreCase("yes"));
        return selectedCheese;
    }

    //*Getting the cheese picked for this pizza
    public static Cheese getSelectedCheese() {
        return selectedCheese;
    }

    //*Asking the user what type of sauce they want
    public static Sauce sauce() {
        //*Show the sauces and get the choice
        Input.printMenu("What type of sauce would you like?", SAUCES);
        System.out.println("(Sauce is free)");
        int choice = Input.readChoice(1, SAUCES.length);
        String sauce = SAUCES[choice - 1];

        //?Save the sauce
        selectedSauce = new Sauce(sauce, false, true);
        return selectedSauce;
    }

    //*Getting the sauce picked for this pizza
    public static Sauce getSelectedSauce() {
        return selectedSauce;
    }
}
