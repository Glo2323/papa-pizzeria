package com.pluralsight.ui;

import com.pluralsight.models.Meat;
import com.pluralsight.models.Pizza;
import com.pluralsight.models.Topping;
import com.pluralsight.utils.Input;

import java.util.List;

//!Lets the user add or remove meats and toppings on a pizza
public class CustomizeScreen {

    //!Shows the customize menu until the user is done
    public static void customize(Pizza pizza) {
        boolean customizing = true;
        while (customizing) {
            //*Show the customize menu and get the choice
            Input.printMenu("What would you like to change?", "Add a meat", "Add a topping", "Remove a meat", "Remove a topping");
            System.out.println("0) Done");
            int choice = Input.readChoice(0, 4);

            //?Run the choice
            switch (choice) {
                case 1 -> addMeats(pizza);
                case 2 -> addToppings(pizza);
                case 3 -> removeMeat(pizza);
                case 4 -> removeTopping(pizza);
                case 0 -> customizing = false;
            }

            //?Show the updated pizza after each change
            if (choice != 0) {
                System.out.println("Updated pizza: " + pizza);
            }
        }
    }

    //!Asks for meats and adds them to the pizza
    private static void addMeats(Pizza pizza) {
        //*Get the meats the user picks
        List<Meat> newMeats = ToppingScreen.addSelectedMeat();
        //?Add each one to the pizza
        for (Meat meat : newMeats) {
            pizza.addMeat(meat);
        }
    }

    //!Asks for toppings and adds them to the pizza
    private static void addToppings(Pizza pizza) {
        //*Get the toppings the user picks
        List<Topping> newToppings = ToppingScreen.addSelectedToppings();
        //?Add each one to the pizza
        for (Topping topping : newToppings) {
            pizza.addTopping(topping);
        }
    }

    //!Asks which meat to remove and removes it
    private static void removeMeat(Pizza pizza) {
        //?The meats on the pizza now
        List<Meat> meats = pizza.getMeats();
        if (meats.isEmpty()) {
            System.out.println("There are no meats to remove.");
            return;
        }

        //?Make the list of names to show
        String[] names = new String[meats.size()];
        for (int i = 0; i < meats.size(); i++) {
            names[i] = meats.get(i).toString();
        }

        //*Show the meats and get the choice
        Input.printMenu("Which meat would you like to remove?", names);
        System.out.println("0) Cancel");
        int choice = Input.readChoice(0, names.length);

        //?Remove the chosen meat
        if (choice != 0) {
            meats.remove(choice - 1);
            System.out.println("Removed " + names[choice - 1]);
        }
    }

    //!Asks which topping to remove and removes it
    private static void removeTopping(Pizza pizza) {
        //?The toppings on the pizza now
        List<Topping> toppings = pizza.getToppings();
        if (toppings.isEmpty()) {
            System.out.println("There are no toppings to remove.");
            return;
        }

        //?Make the list of names to show
        String[] names = new String[toppings.size()];
        for (int i = 0; i < toppings.size(); i++) {
            names[i] = toppings.get(i).toString();
        }

        //*Show the toppings and get the choice
        Input.printMenu("Which topping would you like to remove?", names);
        System.out.println("0) Cancel");
        int choice = Input.readChoice(0, names.length);

        //?Remove the chosen topping
        if (choice != 0) {
            toppings.remove(choice - 1);
            System.out.println("Removed " + names[choice - 1]);
        }
    }
}
