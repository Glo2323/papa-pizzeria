package com.pluralsight.ui;

import com.pluralsight.utils.Input;

import java.util.ArrayList;
import java.util.List;

public class SidesScreen {
    private static final String[] WING_FLAVORS = {"Buffalo Wings", "BBQ Wings", "Garlic Parmesan Wings", "Hot Honey Wings"};
    private static final String[] DRINK_SIZES = {"Small", "Medium", "Large"};
    private static final String[] DRINK_FLAVORS = {"Coke", "Sprite", "Fanta Orange", "Lemonade", "Water"};

    public static List<String> addingSides() {
        List<String> sides = new ArrayList<>();

        Input.printMenu("Select a side:", "Wings", "Garlic Knots");
        int side = Input.readChoice(1, 2);

        if (side == 1) {
            Input.printMenu("Flavor of wings:", WING_FLAVORS);
            int flavor = Input.readChoice(1, WING_FLAVORS.length);
            sides.add(WING_FLAVORS[flavor - 1]);
        } else {
            sides.add("Garlic Knots");
        }

        return sides;
    }

    public static String drinkSize() {
        Input.printMenu("What size drink would you like?", DRINK_SIZES);
        int choice = Input.readChoice(1, DRINK_SIZES.length);
        return DRINK_SIZES[choice - 1];
    }

    public static String drinkFlavor() {
        Input.printMenu("Select a drink flavor:", DRINK_FLAVORS);
        int choice = Input.readChoice(1, DRINK_FLAVORS.length);
        return DRINK_FLAVORS[choice - 1];
    }
}
