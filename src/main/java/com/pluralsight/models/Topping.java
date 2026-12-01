package com.pluralsight.models;

import java.math.BigDecimal;

public abstract class Topping {

    private String name;
    private static boolean extra;

    //?Creating my topping object
    public Topping(String name, boolean extra) {
        this.name = name;
        Topping.extra = extra;
    }

    //*Creating my getters and setters
    public static boolean isExtra(String meat) {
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

}
