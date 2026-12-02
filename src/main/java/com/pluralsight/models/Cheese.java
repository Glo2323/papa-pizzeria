package com.pluralsight.models;

import java.math.BigDecimal;

//!A cheese topping for the pizza
public class Cheese extends Topping {
    //?Price before extra
    private BigDecimal basePrice;
    //?Price of extra for this size
    private BigDecimal extraPrice;
    //?True if the user asked for extra
    private final boolean extraCheese;

    //?Creating my cheese object
    public Cheese(String name, boolean extra) {
        super(name, extra);
        this.extraCheese = extra;
    }

    //!Price of the cheese on a 10 inch pizza
    public BigDecimal getBasePrice() {
        //?Mozzarella is free
        if (getName().equalsIgnoreCase("Mozzarella")) {
            basePrice = BigDecimal.ZERO;
        } else {
            basePrice = BigDecimal.valueOf(.75);
        }
        //?Extra is $0.05
        extraPrice = BigDecimal.valueOf(.05);

        return addExtra();
    }

    //!Price of the cheese on a 12 inch pizza
    public BigDecimal getMiddlePrice() {
        //?Mozzarella is free
        if (getName().equalsIgnoreCase("Mozzarella")) {
            basePrice = BigDecimal.ZERO;
        } else {
            basePrice = BigDecimal.valueOf(1.50);
        }
        //?Extra is $1.00
        extraPrice = BigDecimal.valueOf(1.00);

        return addExtra();
    }

    //!Price of the cheese on a 14 inch pizza
    public BigDecimal getLargePrice() {
        //?Mozzarella is free
        if (getName().equalsIgnoreCase("Mozzarella")) {
            basePrice = BigDecimal.ZERO;
        } else {
            basePrice = BigDecimal.valueOf(2.25);
        }
        //?Extra is $1.50
        extraPrice = BigDecimal.valueOf(1.50);

        return addExtra();
    }

    //!Adds the extra charge if the user asked for extra
    private BigDecimal addExtra() {
        if (extraCheese) {
            basePrice = basePrice.add(extraPrice);
        }
        return basePrice;
    }
}
