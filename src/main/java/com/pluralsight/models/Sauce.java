package com.pluralsight.models;

import java.math.BigDecimal;

public class Sauce extends  Topping {

    private boolean included;

    //?Creating my sauce object
    public Sauce(String name, boolean extra, boolean included) {
        super(name, extra);
        this.included = included;
    }

    public boolean isIncluded() {
        return included;
    }

    public void setIncluded(boolean included) {
        this.included = included;
    }

    //!Sauce is not charged, so the price is always zero
    @Override
    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }

}
