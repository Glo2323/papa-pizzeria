package com.pluralsight.models;

import java.math.BigDecimal;

//!A meat topping, the price depends on the pizza size
public class Meat extends Topping{
    //?Price before extra
    private  BigDecimal basePrice;
    //?Price of extra for this size
    private BigDecimal extraPrice;

    //?Creating my meat object
    public Meat(String name, boolean extra) {
        super(name, extra);

    }

    //!Price of the meat on a 10 inch pizza
    public BigDecimal getBasePrice() {
        //?Starts at $1.00
        basePrice = BigDecimal.valueOf(1.00);
        //?Extra is $0.05
        extraPrice = BigDecimal.valueOf(.05);
        //?Add the extra if asked for
        if (isExtra()){
             basePrice = basePrice.add(extraPrice);
        }

        return basePrice;
    }

    //!Price of the meat on a 12 inch pizza
    public BigDecimal getMiddlePrice() {
        //?Starts at $2.00
        basePrice = BigDecimal.valueOf(2.00);
        //?Extra is $1.00
        extraPrice = BigDecimal.valueOf(1.00);
        //?Add the extra if asked for
        if (isExtra()){
            basePrice = basePrice.add(extraPrice);
        }

        return basePrice;
    }

    //!Price of the meat on a 14 inch pizza
    public BigDecimal getLargePrice() {
        //?Starts at $3.00
        basePrice = BigDecimal.valueOf(3.00);
        //?Extra is $1.50
        extraPrice = BigDecimal.valueOf(1.50);
        //?Add the extra if asked for
        if (isExtra()){
            basePrice = basePrice.add(extraPrice);
        }

        return basePrice;
    }



}
