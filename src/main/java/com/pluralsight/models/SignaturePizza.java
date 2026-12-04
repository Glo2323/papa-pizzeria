package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

//!A signature pizza with a set price and the toppings it comes with
public class SignaturePizza extends Pizza {
    //?The name, like Hawaiian
    private final String name;
    //?The set price before any changes
    private final BigDecimal fixedPrice;
    //?The meats it comes with, used to find the price of removed meats
    private final List<Meat> defaultMeats;

    //?Creating my signature pizza
    public SignaturePizza(String name, BigDecimal fixedPrice, int size, String typeCrust,
                          List<Meat> meats, List<Topping> toppings, Cheese cheese, Sauce sauce) {
        super(size, typeCrust, new ArrayList<>(meats), new ArrayList<>(toppings), BigDecimal.ZERO);
        setCheese(cheese);
        setSauce(sauce);
        this.name = name;
        this.fixedPrice = fixedPrice;
        //?Keeping a copy of the starting meats
        this.defaultMeats = new ArrayList<>(meats);
    }

    //*Getting the name
    public String getName() {
        return name;
    }

    //!Price is the set price, plus added meats, minus removed meats
    @Override
    public BigDecimal getPrice() {
        //?Price of the meats on the pizza now
        BigDecimal currentMeats = meatCost(getMeats());
        //?Price of the meats it started with
        BigDecimal startingMeats = meatCost(defaultMeats);
        return fixedPrice.add(currentMeats).subtract(startingMeats);
    }
}
