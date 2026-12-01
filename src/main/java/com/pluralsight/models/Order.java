package com.pluralsight.models;

import java.math.BigDecimal;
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
        Pizza p = pizzas.get(0);
        total = total.setScale(2, BigDecimal.ROUND_HALF_UP);
        total = p.getPrice();


        return total;
    }

}
