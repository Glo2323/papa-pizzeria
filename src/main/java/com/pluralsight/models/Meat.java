package com.pluralsight.models;

import java.math.BigDecimal;

public class Meat extends Topping{
    private BigDecimal basePrice = BigDecimal.valueOf(1.00) ;
    private BigDecimal extraPrice = BigDecimal.valueOf(.05);

    //?Creating my meat object
    public Meat(String name, boolean extra, BigDecimal basePrice, BigDecimal extraPrice) {
        super(name, extra);
        this.basePrice = basePrice;
        this.extraPrice = extraPrice;
    }

    //!Creating my method to get the price for the meat
    public BigDecimal getBasePrice() {

        if (isExtra()){
             basePrice.add(extraPrice);

             return basePrice;
        }

        return basePrice;
    }
}
