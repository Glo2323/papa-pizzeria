package com.pluralsight.models;

import java.math.BigDecimal;

//!A sauce for the pizza, sauce is always free
public class Sauce extends  Topping {

    //?True when the sauce is part of the pizza
    private boolean included;

    //?Creating my sauce object
    public Sauce(String name, boolean extra, boolean included) {
        super(name, extra);
        this.included = included;
    }

    //*Checking if the sauce is included on the pizza
    public boolean isIncluded() {
        return included;
    }

    //*Changing whether the sauce is included on the pizza
    public void setIncluded(boolean included) {
        this.included = included;
    }

    //!Sauce is not charged, so the price is always zero
    @Override
    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }

}
