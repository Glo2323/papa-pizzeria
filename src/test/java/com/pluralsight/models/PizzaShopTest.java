package com.pluralsight.models;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the Papa Pizzeria models.
 *
 * Each test follows the Arrange / Act / Assert pattern and checks one small
 * piece of behaviour (a "unit"). Run them with `mvn test` or from IntelliJ.
 */
class PizzaShopTest {

    /**
     * Small helper for comparing money values.
     *
     * BigDecimal.equals() also compares the scale (so 5.5 is NOT equal to 5.50),
     * but compareTo() only compares the numeric value. We use compareTo() here so
     * "5.50" and "5.5" are treated as the same amount of money.
     */
    private void assertMoney(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual),
                "Expected $" + expected + " but was $" + actual);
    }

    //*A plain 10-inch pizza with no extras should cost only the $5.50 base price.
    @Test
    @DisplayName("10-inch pizza with no extras costs $5.50")
    void pizzaBasePriceFor10Inch() {
        // Arrange: a 10-inch pizza with empty meat/topping lists and no cheese or sauce
        Pizza pizza = new Pizza(10, "Hand Tossed",
                new ArrayList<>(), new ArrayList<>(), BigDecimal.ZERO);

        // Act: ask the pizza to work out its price
        BigDecimal price = pizza.getPrice();

        // Assert: only the base price for a 10-inch pizza is charged
        assertMoney("5.50", price);
    }


    //*Drinks are priced by size: Small $2.00, Medium $2.50, Large $3.00.
    @Test
    @DisplayName("Drink prices follow the size")
    void drinkPriceDependsOnSize() {
        // Arrange + Act: create a drink for each size and read its price
        BigDecimal small = new Drinks("Coke", "Small").getPrice();
        BigDecimal medium = new Drinks("Coke", "Medium").getPrice();
        BigDecimal large = new Drinks("Coke", "Large").getPrice();

        // Assert: each size has the expected price
        assertMoney("2.00", small);
        assertMoney("2.50", medium);
        assertMoney("3.00", large);
    }


    //*The order total should add up every pizza and every drink in the order.
    @Test
    @DisplayName("Order total adds pizzas and drinks")
    void orderTotalAddsPizzasAndDrinks() {
        // Arrange: start with an empty order
        Order order = new Order(new ArrayList<>(), new ArrayList<>(),
                new ArrayList<>(), BigDecimal.ZERO);

        // Act: add one $5.50 pizza and one $2.00 small drink
        order.addPizza(new Pizza(10, "Hand Tossed",
                new ArrayList<>(), new ArrayList<>(), BigDecimal.ZERO));
        order.addDrink(new Drinks("Sprite", "Small"));

        // Assert: $5.50 + $2.00 = $7.50
        assertMoney("7.50", order.getTotal());
    }


    //*Asking for extra meat should add the extra charge on top of the base price.
    @Test
    @DisplayName("Extra meat adds to the base price")
    void meatExtraCostsMore() {
        // Arrange: two pepperoni meats, one normal and one with extra
        Meat normal = new Meat("Pepperoni", false);
        Meat extra = new Meat("Pepperoni", true);

        // Act + Assert: $1.00 normally, plus the $0.05 extra charge when requested
        assertMoney("1.00", normal.getBasePrice());
        assertMoney("1.05", extra.getBasePrice());
    }


     //* A topping should show "(extra)" in its text form when extra was chosen.
    @Test
    @DisplayName("Topping toString marks extra toppings")
    void toppingToStringMarksExtra() {
        // Arrange: the same topping, once normal and once with extra
        Topping normal = new Topping("Onions", false);
        Topping extra = new Topping("Onions", true);

        // Assert: only the extra topping is labelled
        assertEquals("Onions", normal.toString());
        assertEquals("Onions (extra)", extra.toString());
    }
}
