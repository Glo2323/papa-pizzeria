package com.pluralsight.ui;

import com.pluralsight.models.*;

import java.math.BigDecimal;
import java.util.List;

public class OrderScreen {
    private Order order;
    private static BigDecimal total;
    private boolean confirmed;



    public static void makeOrder(){

        //?initializing each piece of my pizza
        int size = PizzaScreen.pizzaSize();

        String crust = PizzaScreen.typeOfCrust();

        //?Asking for the cheese and sauce on the pizza screen
        PizzaScreen.cheese();
        PizzaScreen.sauce();

        List<Meat> meat = ToppingScreen.addSelectedMeat();

        List<Topping> toppings = ToppingScreen.addSelectedToppings();

        List<String> side = SidesScreen.addingSides();

        String drinkSize = SidesScreen.drinkSize();

        String drinkFlavor = SidesScreen.drinkFlavor();


        //?Creating my pizza with the pieces
        Pizza madePizza = new Pizza(size,crust,meat,toppings,BigDecimal.ZERO);
        madePizza.setCheese(PizzaScreen.getSelectedCheese());
        madePizza.setSauce(PizzaScreen.getSelectedSauce());

        System.out.println("Your Pizza " + madePizza + " has been made!");
        System.out.println("Your side dish" + side + " has been made!");
        System.out.println("Cost of Pizza " + madePizza.getPrice());

        //?Creating my drink
        Drinks madeDrink = new Drinks(drinkSize,drinkFlavor);
        System.out.println("Your Drink " + madeDrink + " has been made!");
        System.out.println("Cost of Drink " + madeDrink.getPrice());

        total = madePizza.getPrice().add(madeDrink.getPrice());

        System.out.println("Your total is " + total );





    }
}
