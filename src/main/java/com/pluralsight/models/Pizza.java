package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Pizza {
    private String typeCrust;
    private int size;
    private List<Topping> toppings;
    private BigDecimal price;

    //?creating the pizza object
    public Pizza(String typeCrust, int size, List<Topping> toppings, BigDecimal price) {
        this.typeCrust = typeCrust;
        this.size = size;
        this.toppings = toppings;
        this.price = price;
    }
    //*Getters and setters for my pizza
    public String getTypeCrust() {
        return typeCrust;
    }

    public void setTypeCrust(String typeCrust) {
        this.typeCrust = typeCrust;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    //!creating a method that adds toppings to my pizza
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

}
