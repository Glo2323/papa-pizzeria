package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.List;

public class Drinks {
    private List flavors;
    private String size;

    public Drinks(List flavors, String size) {
        this.flavors = flavors;
        this.size = size;
    }

    public List getFlavors() {
        return flavors;
    }

    public void setFlavors(List flavors) {
        this.flavors = flavors;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

}
