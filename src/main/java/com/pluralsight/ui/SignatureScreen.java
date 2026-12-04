package com.pluralsight.ui;

import com.pluralsight.models.Cheese;
import com.pluralsight.models.Meat;
import com.pluralsight.models.Sauce;
import com.pluralsight.models.SignaturePizza;
import com.pluralsight.models.Topping;
import com.pluralsight.utils.Input;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

//!Lets the user pick a signature pizza
public class SignatureScreen {
    //?Signature pizza names, in menu order
    private static final String[] NAMES = {"Hawaiian", "Ultimate Pepperoni", "Simple Cheese"};
    //?Set prices, in menu order
    private static final BigDecimal[] PRICES = {BigDecimal.valueOf(10), BigDecimal.valueOf(9), BigDecimal.valueOf(6)};

    //!Asks for a signature pizza, its size, and its crust, then returns it
    public static SignaturePizza chooseSignature() {
        //*Show the signature pizzas and get the choice
        Input.printMenu("Which signature pizza would you like?", NAMES);
        int choice = Input.readChoice(1, NAMES.length);

        //*Ask for the size and crust
        int size = PizzaScreen.pizzaSize();
        String crust = PizzaScreen.typeOfCrust();

        //?Make the pizza
        return build(choice, size, crust);
    }

    //!Builds the chosen signature pizza with its toppings
    private static SignaturePizza build(int choice, int size, String crust) {
        //?Every signature pizza has Mozzarella and Marinara
        Cheese cheese = new Cheese("Mozzarella", false);
        Sauce sauce = new Sauce("Marinara", false, true);
        List<Meat> meats = new ArrayList<>();
        List<Topping> toppings = new ArrayList<>();

        if (choice == 1) {
            //?Hawaiian has bacon, ham, and pineapple
            meats.add(new Meat("Bacon", false));
            meats.add(new Meat("Ham", false));
            toppings.add(new Topping("Pineapple", false));
        } else if (choice == 2) {
            //?Ultimate Pepperoni has extra pepperoni
            meats.add(new Meat("Pepperoni", true));
        }
        //?Simple Cheese has no extra meats or toppings

        return new SignaturePizza(NAMES[choice - 1], PRICES[choice - 1], size, crust, meats, toppings, cheese, sauce);
    }
}
