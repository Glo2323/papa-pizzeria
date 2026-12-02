package com.pluralsight.ui;

import com.pluralsight.models.Meat;
import com.pluralsight.models.Order;
import com.pluralsight.models.Pizza;
import com.pluralsight.models.Topping;

import java.math.BigDecimal;
import java.util.List;

public class OrderScreen {
    private Order order;
    private BigDecimal total;
    private boolean confirmed;



    public static void makeOrder(){

        //?initializing each piece of my pizza
        int size = PizzaScreen.pizzaSize();

        String crust = PizzaScreen.typeOfCrust();

        List<Meat> meat = ToppingScreen.addSelectedMeat();

        List<Topping> toppings = ToppingScreen.addSelectedToppings();

        List<String> side = SidesScreen.addingSides();

        List<String> drink = SidesScreen.addingDrinks();

        //?Creating my pizza with the pieces
        Pizza madePizza = new Pizza(size,crust,meat,toppings,BigDecimal.ZERO);






    }
}
