package com.pluralsight.ui;

import com.pluralsight.models.Cheese;
import com.pluralsight.models.Sauce;
import com.pluralsight.utils.Input;

public class PizzaScreen {
    private static Cheese selectedCheese;
    private static Sauce selectedSauce;

    //?Creating my users options to the prompt
    private static final int[] SIZES = {10, 12, 14};
    private static final String[] CRUSTS = {"Parmesan Stuffed Crust", "Hand Tossed", "Thin Crust"};
    private static final String[] CHEESES = {"Mozzarella", "Cheddar", "Parmesan", "Provolone"};
    private static final String[] SAUCES = {"Marinara", "Alfredo", "BBQ", "Buffalo", "Garlic Parmesan"};

    //?Asking the user what size pizza they want
    public static int pizzaSize() {
        Input.printMenu("What size pizza would you like?", "10\"", "12\"", "14\"");
        //*Ask the user to pick a number corresponding to what they want
        int choice = Input.readChoice(1, SIZES.length);
        //*Have to subtract 1 from their choice because array list start from 0 but the options start at 1
        return SIZES[choice - 1];
    }
    //?Asking the user what type of pizza crust they want
    public static String typeOfCrust() {
        Input.printMenu("What type of crust would you like?", CRUSTS);
        int choice = Input.readChoice(1, CRUSTS.length);
        return CRUSTS[choice - 1];
    }

    //?Asking the user what type of cheese they want
    public static Cheese cheese() {
        Input.printMenu("What type of cheese would you like?", CHEESES);
        System.out.println("(Mozzarella is free)");
        int choice = Input.readChoice(1, CHEESES.length);
        String cheese = CHEESES[choice - 1];

        System.out.println("Would you like extra " + cheese + "? (yes/no)");
        String extra = Input.readLine();

        selectedCheese = new Cheese(cheese, extra.equalsIgnoreCase("yes"));
        return selectedCheese;
    }

    //*Letting the pizza know which cheese was picked
    public static Cheese getSelectedCheese() {
        return selectedCheese;
    }

    //*Asking the user what type of sauce they want
    public static Sauce sauce() {
        Input.printMenu("What type of sauce would you like?", SAUCES);
        System.out.println("(Sauce is free)");
        int choice = Input.readChoice(1, SAUCES.length);
        String sauce = SAUCES[choice - 1];

        selectedSauce = new Sauce(sauce, false, true);
        return selectedSauce;
    }

    //*Letting the pizza know which sauce was picked
    public static Sauce getSelectedSauce() {
        return selectedSauce;
    }
}
