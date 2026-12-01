package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Drinks {
    private List<Flavor> flavors;
    private String size;

    //?Creating my Drinks
    public Drinks(List<Flavor> flavors, String size) {
        this.flavors = flavors;
        this.size = size;
    }

    public List<Flavor> getFlavors() {
        return flavors;
    }

    public void setFlavors(List<Flavor> flavors) {
        this.flavors = flavors;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }
}
