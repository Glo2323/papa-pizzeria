package com.pluralsight.models;

import java.math.BigDecimal;

public abstract class Topping {

    private String name;
    private BigDecimal price;
    private boolean extra;

    public Topping(String name) {
        this.name = name;
    }

    public Topping(String name, BigDecimal price, boolean extra) {
        this.name = name;
        this.price = price;
        this.extra = extra;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
