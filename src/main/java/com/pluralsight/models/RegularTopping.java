package com.pluralsight.models;

//!A regular topping that can be included on the pizza or added as extra
public class RegularTopping extends Topping {

    //?True when the topping comes included with the pizza
    private boolean included;

    //?Creating my Regular topping object
    public RegularTopping(String name, boolean extra, boolean included) {
        super(name, extra);
        this.included = included;
    }

    //*Checking if the topping is included with the pizza
    public boolean isIncluded() {
        return included;
    }

    //*Changing whether the topping is included with the pizza
    public void setIncluded(boolean included) {
        this.included = included;
    }
}
