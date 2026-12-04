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

//!The main menus: start, add items, and checkout
public class HomeScreen {

    //?The order being built
    private static Order order = new Order(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), BigDecimal.ZERO);

    //!Shows the welcome message
    public static  void displayWelcome() throws InterruptedException {
        Thread.sleep(500);
        System.out.println("🍕 Welcome to Papa-Pizzeria! 🍕");
        Thread.sleep(500);
        System.out.println("Home of the freshest pizzas in town.");
        Thread.sleep(500);
        System.out.println("We're happy to serve you!");
        Thread.sleep(500);
    }

    //!Asks if the user wants to build a pizza or pick a signature one, then adds it to the order
    public static void addPizza() {
        //*Ask how they want the pizza
        Input.printMenu("How would you like your pizza?", "Build your own pizza", "Pick a signature pizza");
        int type = Input.readChoice(1, 2);

        Pizza pizza;
        if (type == 2) {
            //?Pick a signature pizza, then ask about changing it
            pizza = SignatureScreen.chooseSignature();
            System.out.println("Your pizza: " + pizza);
            System.out.println("Would you like to customize it? (yes/no)");
            if (Input.readYesNo()) {
                CustomizeScreen.customize(pizza);
            }
        } else {
            //?Build your own, asking each question
            int size = PizzaScreen.pizzaSize();
            String crust = PizzaScreen.typeOfCrust();
            Cheese cheese = PizzaScreen.cheese();
            Sauce sauce = PizzaScreen.sauce();
            List<Meat> meats = ToppingScreen.addSelectedMeat();
            List<Topping> toppings = ToppingScreen.addSelectedToppings();

            //?Make the pizza
            pizza = new Pizza(size, crust, meats, toppings, BigDecimal.ZERO);
            pizza.setCheese(cheese);
            pizza.setSauce(sauce);
        }

        //?Add it to the order and show the prices
        order.addPizza(pizza);
        System.out.println("Your pizza has been added to the order!");
        System.out.println("Pizza price: $" + String.format("%.2f", pizza.getPrice()));
        System.out.println("Order total so far: $" + String.format("%.2f", order.getTotal()));
    }

    //!Asks for a drink and adds it to the order
    public static void addDrink() {
        //?Ask for the size and flavor
        String size = SidesScreen.drinkSize();
        String flavor = SidesScreen.drinkFlavor();

        //?Make the drink
        Drinks drink = new Drinks(flavor, size);

        //?Add it to the order and show the prices
        order.addDrink(drink);
        System.out.println("Your drink has been added to the order!");
        System.out.println("Drink price: $" + String.format("%.2f", drink.getPrice()));
        System.out.println("Order total so far: $" + String.format("%.2f", order.getTotal()));
    }

    //!Asks for sides and adds them to the order
    public static void addSides() {
        //?Ask which sides
        List<String> sides = SidesScreen.addingSides();

        //?Add each side
        for (String side : sides) {
            order.addSide(new Sides(side));
        }
        System.out.println("Your side has been added to the order!");
        System.out.println("Sides are free, so your total did not change.");
        System.out.println("Order total so far: $" + String.format("%.2f", order.getTotal()));
    }

    //!The start menu: new order or exit
    public static void startNewOrder(){
        //? try this and if any errors happens catch it for me
        try {
            //*Start menu loop
            boolean menuRunning = true;
            while (menuRunning) {

                //*Show the start menu
                System.out.println("""
                        Which would you like to do?:
                        1) New Order
                        2) Exit""");

                //*Get the choice
                int choice = Input.readChoice(1, 2);

                //?Go to the choice
                switch (choice) {
                    case 1 -> {
                        //?Start with an empty order
                        order.clear();
                        menuScreen();
                    }
                    case 2 -> menuRunning = false;
                }

            }

        }
        catch (Exception e) {
            //?Show the error
            System.out.println("Error!! " + e.getMessage());
        }

    }


    //!The order menu: add items or checkout
    public  static void menuScreen() {
        try {
            //?Keep showing the menu until the user leaves it
            boolean menuRunning = true;
            while (menuRunning) {

                //*Show the current total and the menu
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

                //*Get the choice
                int section = Input.readChoice(0, 4);

                //?Run the choice
                switch (section) {
                    case 1 -> addPizza();
                    case 2 -> addDrink();
                    case 3 -> addSides();
                    case 4 -> {
                        //?If the order was placed, clear it and go back to the start menu
                        if (OrderScreen.checkout(order)) {
                            order.clear();
                            menuRunning = false;
                        }
                    }
                    //?Leave the order menu
                    case 0 -> menuRunning = false;
                    default -> System.out.println("Please choose 0, 1, 2, 3, or 4.");
                }


            }

        } catch (Exception e) {
            //?Show the error
            System.out.println("Error!! " + e.getMessage());
        }
    }
}
