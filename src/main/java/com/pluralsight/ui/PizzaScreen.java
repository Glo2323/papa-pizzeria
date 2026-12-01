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
                //*setting the pizza size to the users choice
                int size = sc.nextInt();


                System.out.println("""
                        What type of crust would you like?
                        Parmesan Stuffed Crust
                        Hand Tossed
                        Thin Crust
                        """);

                String type = sc.next();

                System.out.println("Would you like to add Toppings? ");
                String add = sc.next();
                switch (add) {
                    case "Yes" -> ToppingScreen.addTopping();

                    case "No"-> menuRunning = false;
                }


            }


        } catch (Exception e) {
            System.out.println("Error!! " + e.getMessage());
        }

        }

    }


