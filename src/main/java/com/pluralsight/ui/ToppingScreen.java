package com.pluralsight.ui;

import com.pluralsight.models.Meat;
import com.pluralsight.models.Topping;
import com.pluralsight.utils.Input;

import java.util.ArrayList;
import java.util.List;

public class ToppingScreen {
    private static final String[] MEATS = {"Chicken", "Bacon", "Steak", "Sausage", "Pepperoni"};
    private static final String[] TOPPINGS = {"Jalapeno Peppers", "Onions", "Banana Peppers", "Diced Tomatoes",
            "Black Olives", "Mushrooms", "Pineapple", "Green Peppers", "Spinach"};

    public static List<Meat> addSelectedMeat() {
        List<Meat> selectedMeats = new ArrayList<>();

        boolean pickingMeat = true;
        while (pickingMeat) {
            Input.printMenu("What type of meat would you like? (Pick one at a time)", MEATS);
            System.out.println("0) Done");
            int choice = Input.readChoice(0, MEATS.length);

            if (choice == 0) {
                pickingMeat = false;
            } else {
                String meat = MEATS[choice - 1];
                System.out.println("Would you like extra " + meat + "? (yes/no)");
                String extra = Input.readLine();
                selectedMeats.add(new Meat(meat, extra.equalsIgnoreCase("yes")));
            }
        }

        return selectedMeats;
    }

    public static List<Topping> addSelectedToppings() {
        List<Topping> selectedToppings = new ArrayList<>();

        boolean pickingToppings = true;
        while (pickingToppings) {
            Input.printMenu("What topping would you like? (Pick one at a time)", TOPPINGS);
            System.out.println("0) Done");
            int choice = Input.readChoice(0, TOPPINGS.length);

            if (choice == 0) {
                pickingToppings = false;
            } else {
                String topping = TOPPINGS[choice - 1];
                System.out.println("Would you like extra " + topping + "? (yes/no)");
                String extra = Input.readLine();
                selectedToppings.add(new Topping(topping, extra.equalsIgnoreCase("yes")));
            }
        }

        return selectedToppings;
    }
}
