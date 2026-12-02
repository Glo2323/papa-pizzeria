package com.pluralsight.models;

import java.math.BigDecimal;

public class Topping {

    private String name;
    private boolean extra;

    //?Creating my topping object
    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    //*Creating my getters and setters
    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return null;
    }

    //*Printing the topping name instead of the object address
    @Override
    public String toString() {
        if (extra) {
            return name + " (extra)";
        }
        return name;
    }

}
