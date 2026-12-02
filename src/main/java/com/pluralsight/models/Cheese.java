package com.pluralsight.models;

import java.math.BigDecimal;

public class Cheese extends Topping {
    private BigDecimal basePrice;
    private BigDecimal extraPrice;
    private final boolean extraCheese;

    //?Creating my cheese object
    public Cheese(String name, boolean extra) {
        super(name, extra);
        this.extraCheese = extra;
    }

    //!Creating my method to get the price for the cheese
    public BigDecimal getBasePrice() {
        if (getName().equalsIgnoreCase("Mozzarella")) {
            basePrice = BigDecimal.ZERO;
        } else {
            basePrice = BigDecimal.valueOf(.75);
        }
        extraPrice = BigDecimal.valueOf(.05);

        return addExtra();
    }

    //!Creating my method to get the price for the cheese
    public BigDecimal getMiddlePrice() {
        if (getName().equalsIgnoreCase("Mozzarella")) {
            basePrice = BigDecimal.ZERO;
        } else {
            basePrice = BigDecimal.valueOf(1.50);
        }
        extraPrice = BigDecimal.valueOf(1.00);

        return addExtra();
    }

    //!Creating my method to get the price for the cheese
    public BigDecimal getLargePrice() {
        if (getName().equalsIgnoreCase("Mozzarella")) {
            basePrice = BigDecimal.ZERO;
        } else {
            basePrice = BigDecimal.valueOf(2.25);
        }
        extraPrice = BigDecimal.valueOf(1.50);

        return addExtra();
    }

    //!Adding the extra charge if they asked for extra cheese
    private BigDecimal addExtra() {
        if (extraCheese) {
            basePrice = basePrice.add(extraPrice);
        }
        return basePrice;
    }
}
