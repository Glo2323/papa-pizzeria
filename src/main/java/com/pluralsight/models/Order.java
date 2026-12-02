package com.pluralsight.models;

import java.math.BigDecimal;
import java.math.RoundingMode;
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

        //?Sides do not have a price method yet, so they are not added here

        return total.setScale(2, RoundingMode.HALF_UP);
    }

}
