package com.pluralsight.models;

import java.math.BigDecimal;

//!A side on the order, like Garlic Knots or wings. Sides are free
public class Sides {

    //?The name of the side
    private String name;
    //?Creating my sides object
    public Sides(String name) {
        this.name = name;
    }

    //*Getting the name of the side
    public String getName() {
        return name;
    }

    //*Changing the name of the side
    public void setName(String name) {
        this.name = name;
    }

    //*Printing the side name instead of the object address
    @Override
    public String toString() {
        return name;
    }
}
