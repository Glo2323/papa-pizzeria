package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Pizza {
    private String typeCrust;
    private int size;
    private List<Topping> toppings;
    private BigDecimal price;
    private List<Meat> meats;
    private Cheese cheese;
    private Sauce sauce;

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

    public Cheese getCheese() {
        return cheese;
    }

    public void setCheese(Cheese cheese) {
        this.cheese = cheese;
    }

    public Sauce getSauce() {
        return sauce;
    }

    public void setSauce(Sauce sauce) {
        this.sauce = sauce;
    }

    //!Creating a method to get the prices of the pizza
    public BigDecimal getPrice() {
        BigDecimal meatPrice = BigDecimal.ZERO;
        if (meats != null) {
            //?Charging for every meat on the pizza, not just the first one
            for (Meat meat : meats) {
                if (size == 10) {
                    meatPrice = meatPrice.add(meat.getBasePrice());
                } else if (size == 12) {
                    meatPrice = meatPrice.add(meat.getMiddlePrice());
                } else if (size == 14) {
                    meatPrice = meatPrice.add(meat.getLargePrice());
                }
            }
        }

        BigDecimal cheesePrice = BigDecimal.ZERO;
        if (cheese != null) {
            if (size == 10) {
                cheesePrice = cheese.getBasePrice();
            } else if (size == 12) {
                cheesePrice = cheese.getMiddlePrice();
            } else if (size == 14) {
                cheesePrice = cheese.getLargePrice();
            }
        }

        //*Sauce is free, but we still add its price to keep it like the other toppings
        BigDecimal saucePrice = BigDecimal.ZERO;
        if (sauce != null) {
            saucePrice = sauce.getPrice();
        }

        if (size == 10) {
            price = BigDecimal.valueOf(5.50).add(meatPrice).add(cheesePrice).add(saucePrice);
        } else if (size == 12) {
            price = BigDecimal.valueOf(7.00).add(meatPrice).add(cheesePrice).add(saucePrice);
        } else if (size == 14) {
            price = BigDecimal.valueOf(8.50).add(meatPrice).add(cheesePrice).add(saucePrice);
        } else {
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

    //*Printing the whole pizza instead of the object address
    @Override
    public String toString() {
        String cheeseName = (cheese != null) ? cheese.toString() : "none";
        String sauceName = (sauce != null) ? sauce.toString() : "none";
        String meatList = (meats == null || meats.isEmpty()) ? "none" : meats.toString();
        String toppingList = (toppings == null || toppings.isEmpty()) ? "none" : toppings.toString();

        return size + "\" " + typeCrust
                + " | Cheese: " + cheeseName
                + " | Sauce: " + sauceName
                + " | Meats: " + meatList
                + " | Toppings: " + toppingList
                + " | $" + String.format("%.2f", getPrice());
    }

}
