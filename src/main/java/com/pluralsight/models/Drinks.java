package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

//!A drink in the order
public class Drinks {
    //?The flavor, like Coke
    private String flavors;
    //?The size: Small, Medium, or Large
    private String size;

    //?Creating my Drinks
    public Drinks(String flavors, String size) {
        this.flavors = flavors;
        this.size = size;
    }

    //*Getting the flavor
    public String getFlavors() {
        return flavors;
    }

    //*Changing the flavor
    public void setFlavors(String flavors) {
        this.flavors = flavors;
    }

    //*Getting the size
    public String getSize() {
        return size;
    }

    //*Changing the size
    public void setSize(String size) {
        this.size = size;
    }

    //*Showing the size and flavor
    @Override
    public String toString() {
        return size + " " + flavors;
    }

    //!Gets the price of the drink from its size
    public BigDecimal getPrice() {
        //?Starts at 0
        BigDecimal price = new BigDecimal(0);
        //?Small is $2.00
        if (size.equalsIgnoreCase("Small")) {
            price = BigDecimal.valueOf(2.00);
        }
        //?Medium is $2.50
        else if (size.equalsIgnoreCase("Medium")) {
            price = BigDecimal.valueOf(2.50);
        }
        //?Large is $3.00
        else if (size.equalsIgnoreCase("Large")) {
            price = BigDecimal.valueOf(3.00);
        }


        return price;
    }
}
