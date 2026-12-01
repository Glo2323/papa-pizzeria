package com.pluralsight.ui;

import com.pluralsight.models.Meat;
import com.pluralsight.models.Pizza;
import com.pluralsight.models.Topping;

import java.util.List;
import java.util.Scanner;

public class PizzaScreen {
    private static List<Pizza> pizzas;
    private static List<Topping> toppings;
    private static List<String> meats;
        static Scanner sc = new Scanner(System.in);

    public static void order() {
        try {


            //*Creating my menu screen so
            boolean menuRunning = true;
            while (menuRunning) {
                //*asking users for size of pizza
                System.out.println("""
                        What size Pizza would you like to order?
                        10'
                        12'
                        14'""");
                //*storing users answer
                int size = sc.nextInt();
                //*Placeholder
                sc.nextLine();

                //*asking users for type of crust
                System.out.println("""
                        What type of crust would you like?
                        Parmesan Stuffed Crust
                        Hand Tossed
                        Thin Crust
                        """);
                //*storing users answer
                String type = sc.nextLine();




                menuRunning = false;
            }



            System.out.println("""
                    Would you like to add toppings
                    Yes -> takes you to topping menu
                    no -> take you back to HomeScreen
                    """);
            String add = sc.nextLine();
            switch (add.toLowerCase()) {
                case "yes" -> ToppingScreen.addTopping();
                case "no" -> HomeScreen.startNewOrder();
            }


        } catch (Exception e) {
            System.out.println("Error!! " + e.getMessage());
        }

        }

    }


