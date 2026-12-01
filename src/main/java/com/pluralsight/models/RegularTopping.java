package com.pluralsight.models;

public class RegularTopping extends Topping {

    private boolean included;

    //?Creating my Regular topping object
    public RegularTopping(String name, boolean extra, boolean included) {
        super(name, extra);
        this.included = included;
    }

    public boolean isIncluded() {
        return included;
    }

    public void setIncluded(boolean included) {
        this.included = included;
    }
}
