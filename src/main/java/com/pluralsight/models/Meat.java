package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Meat extends Topping{
    private  BigDecimal basePrice;
    private BigDecimal extraPrice;

    //?Creating my meat object
    public Meat(String name, boolean extra, BigDecimal basePrice, BigDecimal extraPrice) {
        super(name, extra);
        this.basePrice = basePrice;
        this.extraPrice = extraPrice;
    }

    //!Creating my method to get the price for the meat
    public BigDecimal getBasePrice() {
        basePrice = BigDecimal.valueOf(1.00);
        extraPrice = BigDecimal.valueOf(.05);
        String meat = getName();
        if (isExtra(meat)){
             basePrice.add(extraPrice);

             return basePrice;
        }

        return basePrice;
    }

    //!Creating my method to get the price for the meat
    public BigDecimal getMiddlePrice() {
        basePrice = BigDecimal.valueOf(2.00);
        extraPrice = BigDecimal.valueOf(1.00);
        String meat = getName();
        if (isExtra(meat)){
            basePrice.add(extraPrice);

            return basePrice;
        }

        return basePrice;
    }

    //!Creating my method to get the price for the meat
    public BigDecimal getLargePrice() {
        basePrice = BigDecimal.valueOf(3.00);
        extraPrice = BigDecimal.valueOf(1.50);
        String meat = getName();
        if (isExtra(meat)){
            basePrice.add(extraPrice);

            return basePrice;
        }

        return basePrice;
    }



}
