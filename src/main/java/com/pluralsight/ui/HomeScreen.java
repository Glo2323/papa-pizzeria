package com.pluralsight.ui;

import com.pluralsight.models.Cheese;
import com.pluralsight.models.Drinks;
import com.pluralsight.models.Meat;
import com.pluralsight.models.Order;
import com.pluralsight.models.Pizza;
import com.pluralsight.models.Sauce;
import com.pluralsight.models.Sides;
import com.pluralsight.models.Topping;
import com.pluralsight.utils.Colors;
import com.pluralsight.utils.Input;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

//!The main menus: start, add items, and checkout
public class HomeScreen {

    //?The order being built
    private static Order order = new Order(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), BigDecimal.ZERO);

    //!Shows the banner and the welcome message
    public static  void displayWelcome() throws InterruptedException {
        //?Show the banner
        Banner.show();
        Thread.sleep(500);
        System.out.println(Colors.YELLOW + "🍕 Welcome to Papa-Pizzeria! 🍕" + Colors.RESET);
        Thread.sleep(500);
        System.out.println("Home of the freshest pizzas in town.");
        Thread.sleep(500);
        System.out.println("We're happy to serve you!");
        Thread.sleep(500);
    }

    //!Asks if the user wants to build a pizza or pick a signature one, then adds it to the order
    public static void addPizza() {
        //*Ask how they want the pizza
        Input.printMenu("How would you like your pizza?", "Build your own pizza 🍕", "Pick a signature pizza 🌟");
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

        //?Add it to the order and show the pizza price
        order.addPizza(pizza);
        System.out.println("Your pizza has been added to the order!");
        System.out.println("Pizza price: $" + String.format("%.2f", pizza.getPrice()));
    }

    //!Asks for a drink and adds it to the order
    public static void addDrink() {
        //?Ask for the size and flavor
        String size = SidesScreen.drinkSize();
        String flavor = SidesScreen.drinkFlavor();

        //?Make the drink
        Drinks drink = new Drinks(flavor, size);

        //?Add it to the order and show the drink price
        order.addDrink(drink);
        System.out.println("Your drink has been added to the order!");
        System.out.println("Drink price: $" + String.format("%.2f", drink.getPrice()));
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
    }

    //!The start menu: new order or exit
    public static void startNewOrder(){
        //? try this and if any errors happens catch it for me
        try {
            //*Start menu loop
            boolean menuRunning = true;
            while (menuRunning) {

                //*Show the start menu and get the choice
                Input.printMenu("Which would you like to do?", "New Order", "Exit");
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

                //*Show the running total in a box
                Input.printBox("Current total: $" + String.format("%.2f", order.getTotal()));

                //*Show the order menu and get the choice
                Input.printMenuWithZero("===== New Order =====", "Cancel Order", "Add Pizza 🍕", "Add Drink 🥤", "Add Sides 🍗", "Checkout");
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
                }


            }

        } catch (Exception e) {
            //?Show the error
            System.out.println("Error!! " + e.getMessage());
        }
    }
}
