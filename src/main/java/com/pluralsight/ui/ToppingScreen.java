package com.pluralsight.ui;

import com.pluralsight.models.Meat;
import com.pluralsight.models.Topping;
import com.pluralsight.utils.Input;

import java.util.ArrayList;
import java.util.List;

//!Asks for the meats and toppings on the pizza
public class ToppingScreen {
    //?Meats, in menu order
    private static final String[] MEATS = {"Chicken", "Bacon", "Steak", "Sausage", "Pepperoni", "Ham"};
    //?Toppings, in menu order
    private static final String[] TOPPINGS = {"Jalapeno Peppers", "Onions", "Banana Peppers", "Diced Tomatoes",
            "Black Olives", "Mushrooms", "Pineapple", "Green Peppers", "Spinach"};

    //!Asks for meats until the user picks 0 (Done)
    public static List<Meat> addSelectedMeat() {
        //?The meats picked for this pizza
        List<Meat> selectedMeats = new ArrayList<>();

        boolean pickingMeat = true;
        while (pickingMeat) {
            //*Show the meats and get the choice
            Input.printMenu("What type of meat would you like? (Pick one at a time)", MEATS);
            System.out.println("0) Done");
            int choice = Input.readChoice(0, MEATS.length);

            if (choice == 0) {
                //?Stop when Done is picked
                pickingMeat = false;
            } else {
                //?Save the meat with or without extra
                String meat = MEATS[choice - 1];
                System.out.println("Would you like extra " + meat + "? (yes/no)");
                String extra = Input.readLine();
                selectedMeats.add(new Meat(meat, extra.equalsIgnoreCase("yes")));
            }
        }

        return selectedMeats;
    }

    //!Asks for toppings until the user picks 0 (Done)
    public static List<Topping> addSelectedToppings() {
        //?The toppings picked for this pizza
        List<Topping> selectedToppings = new ArrayList<>();

        boolean pickingToppings = true;
        while (pickingToppings) {
            //*Show the toppings and get the choice
            Input.printMenu("What topping would you like? (Pick one at a time)", TOPPINGS);
            System.out.println("0) Done");
            int choice = Input.readChoice(0, TOPPINGS.length);

            if (choice == 0) {
                //?Stop when Done is picked
                pickingToppings = false;
            } else {
                //?Save the topping with or without extra
                String topping = TOPPINGS[choice - 1];
                System.out.println("Would you like extra " + topping + "? (yes/no)");
                String extra = Input.readLine();
                selectedToppings.add(new Topping(topping, extra.equalsIgnoreCase("yes")));
            }
        }

        return selectedToppings;
    }
}
