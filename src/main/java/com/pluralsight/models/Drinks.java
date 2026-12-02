package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Drinks {
    private String flavors;
    private String size;

    //?Creating my Drinks
    public Drinks(String flavors, String size) {
        this.flavors = flavors;
        this.size = size;
    }

    public String getFlavors() {
        return flavors;
    }

    public void setFlavors(String flavors) {
        this.flavors = flavors;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    //*Printing the drink size and flavor instead of the object address
    @Override
    public String toString() {
        return size + " " + flavors;
    }

    //!Creating a method to get my prices for the drinks
    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal(0);
        if (size.equalsIgnoreCase("Small")) {
            price = BigDecimal.valueOf(2.00);
        }
        else if (size.equalsIgnoreCase("Medium")) {
            price = BigDecimal.valueOf(2.50);
        }
        else if (size.equalsIgnoreCase("Large")) {
            price = BigDecimal.valueOf(3.00);
        }


        return price;
    }
}
