package com.pluralsight.models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Pizza> pizzas;
    private  List<Drinks> drinks;
    private  List<Sides> sides;
    private BigDecimal total;

    //?Creating my order
    public Order(List<Pizza> pizzas, List<Drinks> drinks, List<Sides> sides, BigDecimal total) {
        this.pizzas = pizzas;
        this.drinks = drinks;
        this.sides = sides;
        this.total = total;
    }

    //*Getters for everything in the order
    public List<Pizza> getPizzas() {
        return pizzas;
    }

    public List<Drinks> getDrinks() {
        return drinks;
    }

    public List<Sides> getSides() {
        return sides;
    }

    public void addPizza(Pizza pizza){
        pizzas.add(pizza);
    }

    public void addDrink(Drinks drink){
        drinks.add(drink);
    }

    public void addSide(Sides side){
        sides.add(side);

    }

    //!Emptying the order so a new one can start
    public void clear() {
        pizzas.clear();
        drinks.clear();
        sides.clear();
        total = BigDecimal.ZERO;
    }

    //*Building the lines that describe everything in the order
    public List<String> getDetails() {
        List<String> details = new ArrayList<>();

        details.add("Pizzas:");
        if (pizzas.isEmpty()) {
            details.add("  none");
        } else {
            for (Pizza pizza : pizzas) {
                details.add("  " + pizza);
            }
        }

        details.add("Drinks:");
        if (drinks.isEmpty()) {
            details.add("  none");
        } else {
            for (Drinks drink : drinks) {
                details.add("  " + drink + " | $" + String.format("%.2f", drink.getPrice()));
            }
        }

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

    public BigDecimal getTotal() {
        total = BigDecimal.ZERO;

        //?Adding up the price of every pizza
        for (Pizza pizza : pizzas) {
            total = total.add(pizza.getPrice());
        }

        //?Adding up the price of every drink
        for (Drinks drink : drinks) {
            total = total.add(drink.getPrice());
        }


        return total.setScale(2, RoundingMode.HALF_UP);
    }

}
