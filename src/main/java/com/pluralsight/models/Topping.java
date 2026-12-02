package com.pluralsight.models;

import java.math.BigDecimal;

//!Base class for things that go on the pizza
public class Topping {

    //?The name, like Onions
    private String name;
    //?True if the user asked for extra
    private boolean extra;

    //?Creating my topping object
    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    //*Checking if extra was asked for
    public boolean isExtra() {
        return extra;
    }

    //*Changing the extra setting
    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    //*Getting the name
    public String getName() {
        return name;
    }

    //*Changing the name
    public void setName(String name) {
        this.name = name;
    }

    //!Plain toppings have no price
    public BigDecimal getPrice() {
        return null;
    }

    //*Showing the name, with (extra) if asked for
    @Override
    public String toString() {
        //?Add (extra) after the name
        if (extra) {
            return name + " (extra)";
        }
        return name;
    }

}
