package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

//!One pizza in the order
public class Pizza {
    //?The crust, like Hand Tossed
    private String typeCrust;
    //?The size: 10, 12, or 14
    private int size;
    //?The toppings
    private List<Topping> toppings;
    //?The price of the pizza
    private BigDecimal price;
    //?The meats
    private List<Meat> meats;
    //?The cheese
    private Cheese cheese;
    //?The sauce
    private Sauce sauce;

    //?creating the pizza object

    public Pizza(int size, String typeCrust, List<Meat> meats, List<Topping> toppings, BigDecimal price) {
        this.size = size;
        this.typeCrust = typeCrust;
        this.meats = meats;
        this.toppings = toppings;
        this.price = price;
    }

    //*Getting the crust
    public String getTypeCrust() {
        return typeCrust;
    }

    //*Changing the crust
    public void setTypeCrust(String typeCrust) {
        this.typeCrust = typeCrust;
    }

    //*Getting the size
    public int getSize() {
        return size;
    }

    //*Changing the size
    public void setSize(int size) {
        this.size = size;
    }

    //*Getting the toppings
    public List<Topping> getToppings() {
        return toppings;
    }

    //*Changing the toppings
    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    //*Getting the cheese
    public Cheese getCheese() {
        return cheese;
    }

    //*Setting the cheese
    public void setCheese(Cheese cheese) {
        this.cheese = cheese;
    }

    //*Getting the sauce
    public Sauce getSauce() {
        return sauce;
    }

    //*Setting the sauce
    public void setSauce(Sauce sauce) {
        this.sauce = sauce;
    }

    //!Works out the price of the pizza
    public BigDecimal getPrice() {
        //?Price of all the meats
        BigDecimal meatPrice = meatCost(meats);

        //?Cheese price, or 0 if there is no cheese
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

        //*Sauce is free, so its price is 0
        BigDecimal saucePrice = BigDecimal.ZERO;
        if (sauce != null) {
            saucePrice = sauce.getPrice();
        }

        //?Add up the price for the size
        if (size == 10) {
            price = BigDecimal.valueOf(5.50).add(meatPrice).add(cheesePrice).add(saucePrice);
        } else if (size == 12) {
            price = BigDecimal.valueOf(7.00).add(meatPrice).add(cheesePrice).add(saucePrice);
        } else if (size == 14) {
            price = BigDecimal.valueOf(8.50).add(meatPrice).add(cheesePrice).add(saucePrice);
        } else {
            //?Unknown size costs nothing
            price = BigDecimal.ZERO;
        }

        return price;
    }

    //*Changing the price
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    //!Adds a topping to the pizza
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    //*Getting the meats
    public List<Meat> getMeats() {
        return meats;
    }

    //*Adding a meat
    public void addMeat(Meat meat) {
        meats.add(meat);
    }

    //!Adds up the price of a list of meats for this size
    protected BigDecimal meatCost(List<Meat> list) {
        //?Start at zero
        BigDecimal total = BigDecimal.ZERO;
        if (list != null) {
            //?Add each meat
            for (Meat meat : list) {
                if (size == 10) {
                    total = total.add(meat.getBasePrice());
                } else if (size == 12) {
                    total = total.add(meat.getMiddlePrice());
                } else if (size == 14) {
                    total = total.add(meat.getLargePrice());
                }
            }
        }
        return total;
    }

    //*Showing the whole pizza in one line
    @Override
    public String toString() {
        //?Show none if nothing was picked
        String cheeseName = (cheese != null) ? cheese.toString() : "none";
        String sauceName = (sauce != null) ? sauce.toString() : "none";
        String meatList = (meats == null || meats.isEmpty()) ? "none" : meats.toString();
        String toppingList = (toppings == null || toppings.isEmpty()) ? "none" : toppings.toString();

        //?Build the line
        return size + "\" " + typeCrust
                + " | Cheese: " + cheeseName
                + " | Sauce: " + sauceName
                + " | Meats: " + meatList
                + " | Toppings: " + toppingList
                + " | $" + String.format("%.2f", getPrice());
    }

}
