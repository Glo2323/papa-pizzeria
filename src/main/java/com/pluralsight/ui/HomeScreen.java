package com.pluralsight.ui;

import com.pluralsight.models.Cheese;
import com.pluralsight.models.Drinks;
import com.pluralsight.models.Meat;
import com.pluralsight.models.Order;
import com.pluralsight.models.Pizza;
import com.pluralsight.models.Sauce;
import com.pluralsight.models.Sides;
import com.pluralsight.models.Topping;
import com.pluralsight.utils.Input;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class HomeScreen {

    //?Keeping the order while the user adds pizzas, drinks, and sides
    private static Order order = new Order(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), BigDecimal.ZERO);

    //!Creating a method for my homeScreen
    public static  void displayWelcome() throws InterruptedException {
        Thread.sleep(500);
        System.out.println("🍕 Welcome to Papa-Pizzeria! 🍕");
        Thread.sleep(500);
        System.out.println("Home of the freshest pizzas in town.");
        Thread.sleep(500);
        System.out.println("We're happy to serve you!");
        Thread.sleep(500);
    }

    //!Asking all the pizza questions and storing the pizza in the order
    public static void addPizza() {
        //?Asking for each piece of the pizza
        int size = PizzaScreen.pizzaSize();
        String crust = PizzaScreen.typeOfCrust();
        Cheese cheese = PizzaScreen.cheese();
        Sauce sauce = PizzaScreen.sauce();
        List<Meat> meats = ToppingScreen.addSelectedMeat();
        List<Topping> toppings = ToppingScreen.addSelectedToppings();

        //?Creating the pizza from the answers
        Pizza pizza = new Pizza(size, crust, meats, toppings, BigDecimal.ZERO);
        pizza.setCheese(cheese);
        pizza.setSauce(sauce);

        //?Storing the pizza in the order
        order.addPizza(pizza);
        System.out.println("Your pizza has been added to the order!");
        System.out.println("Pizza price: $" + String.format("%.2f", pizza.getPrice()));
        System.out.println("Order total so far: $" + String.format("%.2f", order.getTotal()));
    }

    //!Asking for the drink and storing it in the order
    public static void addDrink() {
        //?Asking for the size and flavor
        String size = SidesScreen.drinkSize();
        String flavor = SidesScreen.drinkFlavor();

        //?Creating the drink from the answers
        Drinks drink = new Drinks(flavor, size);

        //?Storing the drink in the order
        order.addDrink(drink);
        System.out.println("Your drink has been added to the order!");
        System.out.println("Drink price: $" + String.format("%.2f", drink.getPrice()));
        System.out.println("Order total so far: $" + String.format("%.2f", order.getTotal()));
    }

    //!Asking for the sides and storing them in the order
    public static void addSides() {
        //?Asking which sides they want
        List<String> sides = SidesScreen.addingSides();

        //?Storing each side in the order
        for (String side : sides) {
            order.addSide(new Sides(side));
        }
        System.out.println("Your side has been added to the order!");
        System.out.println("Sides are free, so your total did not change.");
        System.out.println("Order total so far: $" + String.format("%.2f", order.getTotal()));
    }

    //!Creating a method that starts the order
    public static void startNewOrder(){
        //? try this and if any errors happens catch it for me
        try {
            //*Creating my menu screen so
            boolean menuRunning = true;
            while (menuRunning) {

                System.out.println("""
                        Which would you like to do?:
                        1) New Order
                        2) Exit""");

                //*Storing users choice
                int choice = Input.readInt();

                //?Making the users choice take them to the menu they choose
                switch (choice) {
                    case 1 -> {
                        order.clear();
                        menuScreen();
                    }
                    case 2 -> menuRunning = false;
                    default -> System.out.println("Please choose 1 or 2.");
                }

            }

        }
        catch (Exception e) {
            System.out.println("Error!! " + e.getMessage());
        }

    }


    public  static void menuScreen() {
        try {
            boolean menuRunning = true;
            while (menuRunning) {

                //*Prompt user for New Order input
                System.out.println("Current total: $" + String.format("%.2f", order.getTotal()));
                System.out.println("""
                    
                    ===== New Order =====
                   
                    What would you like to do?
                    1) Add Pizza
                    2) Add Drink
                    3) Add Sides
                    4) Checkout
                    0) Cancel Order
                    """);

                //?Save users input
                int section = Input.readInt();

                switch (section) {
                    case 1 -> addPizza();
                    case 2 -> addDrink();
                    case 3 -> addSides();
                    case 4 -> {
                        if (OrderScreen.checkout(order)) {
                            order.clear();
                            menuRunning = false;
                        }
                    }
                    case 0 -> menuRunning = false;
                    default -> System.out.println("Please choose 0, 1, 2, 3, or 4.");
                }


            }

        } catch (Exception e) {
            System.out.println("Error!! " + e.getMessage());
        }
    }
}
