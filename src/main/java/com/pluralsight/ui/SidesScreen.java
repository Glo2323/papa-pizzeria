package com.pluralsight.ui;

import com.pluralsight.utils.Input;

import java.util.ArrayList;
import java.util.List;

//!Asks about sides and drinks
public class SidesScreen {
    //?Wing flavors, in menu order
    private static final String[] WING_FLAVORS = {"Buffalo Wings", "BBQ Wings", "Garlic Parmesan Wings", "Hot Honey Wings"};
    //?Drink sizes, in menu order
    private static final String[] DRINK_SIZES = {"Small", "Medium", "Large"};
    //?Drink flavors, in menu order
    private static final String[] DRINK_FLAVORS = {"Coke", "Sprite", "Fanta Orange", "Lemonade", "Water"};

    //!Asks for a side and returns it in a list
    public static List<String> addingSides() {
        //?The sides picked this time
        List<String> sides = new ArrayList<>();

        //*Show the sides and get the choice
        Input.printMenu("Select a side:", "Wings 🍗", "Garlic Knots 🥖");
        int side = Input.readChoice(1, 2);

        if (side == 1) {
            //*Ask for the wing flavor
            Input.printMenu("Flavor of wings:", WING_FLAVORS);
            int flavor = Input.readChoice(1, WING_FLAVORS.length);
            sides.add(WING_FLAVORS[flavor - 1]);
        } else {
            //?Garlic Knots has no flavor
            sides.add("Garlic Knots");
        }

        return sides;
    }

    //!Asks for the drink size and returns it
    public static String drinkSize() {
        //*Show the sizes and get the choice
        Input.printMenu("What size drink would you like?", DRINK_SIZES);
        int choice = Input.readChoice(1, DRINK_SIZES.length);
        return DRINK_SIZES[choice - 1];
    }

    //!Asks for the drink flavor and returns it
    public static String drinkFlavor() {
        //*Show the flavors and get the choice
        Input.printMenu("Select a drink flavor:", DRINK_FLAVORS);
        int choice = Input.readChoice(1, DRINK_FLAVORS.length);
        return DRINK_FLAVORS[choice - 1];
    }
}
