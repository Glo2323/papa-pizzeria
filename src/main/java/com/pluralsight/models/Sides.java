package com.pluralsight.models;

import java.math.BigDecimal;

public class Sides {

    private String name;
    //?Creating my sides object
    public Sides(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
