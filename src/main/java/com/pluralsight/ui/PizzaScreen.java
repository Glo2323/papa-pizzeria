package com.pluralsight.ui;

import com.pluralsight.models.Cheese;
import com.pluralsight.models.Meat;
import com.pluralsight.models.Pizza;
import com.pluralsight.models.Sauce;
import com.pluralsight.models.Topping;

import java.util.List;
import java.util.Locale;
import com.pluralsight.utils.Input;

public class PizzaScreen {
    private static List<Pizza> pizzas;
    private static List<Topping> toppings;
    private static List<String> meats;
    private static Cheese selectedCheese;
    private static Sauce selectedSauce;

    public static int pizzaSize() {

            //*Creating my menu screen
                //*asking users for size of pizza
                System.out.println("""
                        What size Pizza would you like to order?
                        10'
                        12'
                        14'""");
                //*storing users answer
                int size = Input.readInt();

            return size;
        }


        public static String typeOfCrust() {

            //*asking users for type of crust
            System.out.println("""
                        What type of crust would you like?
                        Parmesan Stuffed Crust
                        Hand Tossed
                        Thin Crust
                        """);
            String type = Input.readLine();

            //*storing users answer
            return type;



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
            String cheese = Input.readLine().trim();

            //*asking the user if they want extra
            System.out.println("Would you like extra " + cheese + "?");
            String extra = Input.readLine();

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
            String sauce = Input.readLine().trim();

            selectedSauce = new Sauce(sauce, false, true);
            return selectedSauce;
        }

        //*Letting the pizza know which sauce was picked
        public static Sauce getSelectedSauce() {
            return selectedSauce;
        }

    }
