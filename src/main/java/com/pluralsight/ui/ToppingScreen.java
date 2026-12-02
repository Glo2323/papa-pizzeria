package com.pluralsight.ui;

import com.pluralsight.models.Cheese;
import com.pluralsight.models.Meat;
import com.pluralsight.models.Sauce;
import com.pluralsight.models.Sides;
import com.pluralsight.models.Topping;

import javax.print.DocFlavor;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ToppingScreen {
        private static List<Topping> selectedToppings = new ArrayList<>();
        private static List<Meat> selectedMeats = new ArrayList<>();
        private static Cheese selectedCheese;
        private static Sauce selectedSauce;
        static Scanner sc = new Scanner(System.in);

        public static List<Meat> addSelectedMeat() {

            boolean pickingMeat = true;
            while (pickingMeat) {
                //*asking user for his choice of meat
                System.out.println("""
                        What type of meat would you like?
                        Chicken
                        Bacon
                        Steak
                        Sausage
                        Pepperoni
                        (Please select 1 at a time, Once done selecting type X to move on)""");
                //*storing users choice
                String meat = sc.nextLine().toLowerCase();
                //*seeing if user is ready to exit the meat menu
                if (meat.equalsIgnoreCase("x")) {
                    pickingMeat = false;

                }else {
                    //*asking the user if they want extra
                    System.out.println("Would you like extra " + meat + "?");
                    String extra = sc.nextLine();
                    if (extra.equalsIgnoreCase("yes")) {
                        selectedMeats.add(new Meat(meat, true));
                    } else {
                        selectedMeats.add(new Meat(meat, false));
                    }
                }
            }

                    //?Moving to the next step
                    addSelectedToppings();


                    return selectedMeats;
        }

        //*Asking the user what type of cheese they want
        public static Cheese cheese() {
            System.out.println("""
                    What type of cheese would you like?
                    Mozzarella
                    Cheddar
                    Parmesan
                    Provolone
                    (Mozzarella is free)""");
            //*storing users choice
            String cheese = sc.nextLine().trim();

            //*asking the user if they want extra
            System.out.println("Would you like extra " + cheese + "?");
            String extra = sc.nextLine();

            if (extra.equalsIgnoreCase("yes")) {
                selectedCheese = new Cheese(cheese, true);
            } else {
                selectedCheese = new Cheese(cheese, false);
            }
            return selectedCheese;
        }

        //*Letting the pizza know which cheese was picked
        public static Cheese getSelectedCheese() {
            return selectedCheese;
        }

        //*Asking the user what type of sauce they want
        public static Sauce sauce() {
            System.out.println("""
                    What type of sauce would you like?
                    Marinara
                    Alfredo
                    BBQ
                    Buffalo
                    Garlic Parmesan
                    (Sauce is free)""");
            //*storing users choice
            String sauce = sc.nextLine().trim();

            selectedSauce = new Sauce(sauce, false, true);
            return selectedSauce;
        }

        //*Letting the pizza know which sauce was picked
        public static Sauce getSelectedSauce() {
            return selectedSauce;
        }

        public static List<Topping> addSelectedToppings() {
            try {
                boolean pickingToppings = true;
                while (pickingToppings) {
                    //*asking user for his choice of toppings
                    System.out.println("""
                What type of topping would you like?
                jalapeno peppers
                onions
                banana peppers
                diced tomatoes
                black olives
                mushrooms
                pineapple
                green peppers
                spinach
                (Please select 1 at a time, Once done selecting type X to move on)
                """);
                    //*storing users choice
                    String topping = sc.nextLine();
                    //*seeing if the users want to exit the topping menu
                    if (topping.equalsIgnoreCase("X")) {
                        pickingToppings = false;
                    }else {

                        //*asking the user if they want extra
                        System.out.println("Would you like extra " + topping + "?");
                        String extra = sc.nextLine();
                        if (extra.equalsIgnoreCase("yes")) {
                            selectedToppings.add(new Topping(topping, true));
                        } else {
                            selectedToppings.add(new Topping(topping, false));
                        }
                    }


                }

                System.out.println("""
                    Would you like to order any sides
                    Yes -> takes you to the Sides menu
                    No -> take you back to HomeScreen""");
                String menuSwitch = sc.nextLine().toLowerCase();
                switch (menuSwitch.toLowerCase()) {
                    case "yes" -> SidesScreen.addingSides();
                    case "no" -> HomeScreen.menuScreen();
                }



            } catch (Exception e) {
                System.out.println("Error!! " + e.getMessage());
            }

            return selectedToppings;
        }

    }
