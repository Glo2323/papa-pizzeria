package com.pluralsight.models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

//!The customer's order
public class Order {
    //?All the pizzas
    private List<Pizza> pizzas;
    //?All the drinks
    private  List<Drinks> drinks;
    //?All the sides
    private  List<Sides> sides;
    //?The total price
    private BigDecimal total;

    //?Creating my order
    public Order(List<Pizza> pizzas, List<Drinks> drinks, List<Sides> sides, BigDecimal total) {
        this.pizzas = pizzas;
        this.drinks = drinks;
        this.sides = sides;
        this.total = total;
    }

    //*Getting the pizzas
    public List<Pizza> getPizzas() {
        return pizzas;
    }

    //*Getting the drinks
    public List<Drinks> getDrinks() {
        return drinks;
    }

    //*Getting the sides
    public List<Sides> getSides() {
        return sides;
    }

    //*Adding a pizza
    public void addPizza(Pizza pizza){
        pizzas.add(pizza);
    }

    //*Adding a drink
    public void addDrink(Drinks drink){
        drinks.add(drink);
    }

    //*Adding a side
    public void addSide(Sides side){
        sides.add(side);

    }

    //!Empties the order
    public void clear() {
        pizzas.clear();
        drinks.clear();
        sides.clear();
        total = BigDecimal.ZERO;
    }

    //*Making the lines that describe the order
    public List<String> getDetails() {
        //?The lines to show and save
        List<String> details = new ArrayList<>();

        //?List the pizzas
        details.add("Pizzas:");
        if (pizzas.isEmpty()) {
            details.add("  none");
        } else {
            for (Pizza pizza : pizzas) {
                details.add("  " + pizza);
            }
        }

        //?List the drinks with their price
        details.add("Drinks:");
        if (drinks.isEmpty()) {
            details.add("  none");
        } else {
            for (Drinks drink : drinks) {
                details.add("  " + drink + " | $" + String.format("%.2f", drink.getPrice()));
            }
        }

        //?List the sides, they are free
        details.add("Sides (free):");
        if (sides.isEmpty()) {
            details.add("  none");
        } else {
            for (Sides side : sides) {
                details.add("  " + side);
            }
        }

        return details;
    }

    //!Adds up the whole order
    public BigDecimal getTotal() {
        //?Start from zero
        total = BigDecimal.ZERO;

        //?Add each pizza
        for (Pizza pizza : pizzas) {
            total = total.add(pizza.getPrice());
        }

        //?Add each drink
        for (Drinks drink : drinks) {
            total = total.add(drink.getPrice());
        }


        //?Round to 2 decimals
        return total.setScale(2, RoundingMode.HALF_UP);
    }

}
