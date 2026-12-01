package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Pizza {
    private String typeCrust;
    private int size;
    private List<Topping> toppings;
    private BigDecimal price;
    private List<Meat> meats;

    //?creating the pizza object

    public Pizza(int size, String typeCrust, List<Meat> meats, List<Topping> toppings, BigDecimal price) {
        this.size = size;
        this.typeCrust = typeCrust;
        this.meats = meats;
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

    //!Creating a method to get the prices of the pizza
    public BigDecimal getPrice() {
        Meat meatPrice = meats.get(0);

        if (size == 10 ){
            price = BigDecimal.valueOf(5.50).add(meatPrice.getBasePrice());
        }
        else if (size == 12 ){
            price = BigDecimal.valueOf(7.00).add(meatPrice.getMiddlePrice());
        }
        else if (size == 14 ){
            price = BigDecimal.valueOf(8.50).add(meatPrice.getLargePrice());
        }
        else{
            price = BigDecimal.ZERO;
        }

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
