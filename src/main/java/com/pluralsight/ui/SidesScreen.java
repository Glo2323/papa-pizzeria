package com.pluralsight.ui;

import com.pluralsight.models.Drinks;
import com.pluralsight.models.GarlicKnots;
import com.pluralsight.models.Wings;

import java.util.ArrayList;
import java.util.List;
import com.pluralsight.utils.Input;

public class SidesScreen {
    private Wings wings;
    private GarlicKnots garlicKnots;
    private static List<Drinks> drinks = new ArrayList<>();
    private static List<String> sides = new ArrayList<>();


    public static List<String> addingSides(){
        System.out.println("""
                Select Side
                Wings
                Garlic Knots
                """);

        String side = Input.readLine().toLowerCase();

        if(side.equals("wings")){
            System.out.println("""
                    Flavor of Wings:
                    Buffalo Wings
                    BBQ Wings
                    Garlic Parmesan Wings
                    Hot Honey Wings
                    """);
            String wingFlavor= Input.readLine();

            sides.add(wingFlavor);

        }
        if(side.equals("garlic knots")){
            sides.add("Garlic Knots");
        }

        return sides;
    }

    public static String drinkSize(){
        System.out.println("""
                What size drink would you like
                Small
                Medium
                Large
                """);
        String drinkSize = Input.readLine();

        return drinkSize;
    }

    public static String drinkFlavor(){

        System.out.println("""
                Select Drink Flavor:
                Coke
                Sprite
                Fanta Orange
                Lemonade
                Water
        """);
        String drink = Input.readLine();

        return drink;
    }
}
