package com.pluralsight.ui;

import com.pluralsight.models.Meat;
import com.pluralsight.models.Pizza;
import com.pluralsight.models.Topping;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class PizzaScreen {
    private static List<Pizza> pizzas;
    private static List<Topping> toppings;
    private static List<String> meats;
        static Scanner sc = new Scanner(System.in);

    public static int pizzaSize() {

            //*Creating my menu screen
                //*asking users for size of pizza
                System.out.println("""
                        What size Pizza would you like to order?
                        10'
                        12'
                        14'""");
                //*storing users answer
                int size = sc.nextInt();

                //?PlaceHolder
                sc.nextLine();

            //?Moving to the next step
            typeOfCrust();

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
            String type = sc.nextLine();

            //?Asking what type of cheese they want
            ToppingScreen.cheese();

            //?Asking what type of sauce they want
            ToppingScreen.sauce();

            System.out.println("""
                    Would you like to add toppings
                    yes -> takes you to topping menu
                    no -> take you back to HomeScreen
                    """);
            String add = sc.nextLine().toLowerCase().trim();
            switch (add) {
                case "yes" -> ToppingScreen.addSelectedMeat();
                case "no" -> HomeScreen.menuScreen();
            }
            //*storing users answer
            return type;



        }

    }
