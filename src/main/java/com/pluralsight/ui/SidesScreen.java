package com.pluralsight.ui;

import com.pluralsight.models.Drinks;
import com.pluralsight.models.GarlicKnots;
import com.pluralsight.models.Wings;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SidesScreen {
    private Wings wings;
    private GarlicKnots garlicKnots;
    private static List<Drinks> drinks = new ArrayList<>();
    private static List<String> sides = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static List<String> addingSides(){
        System.out.println("""
                Select Side
                Wings
                Garlic Knots
                """);

        String side = sc.nextLine().toLowerCase();

        if(side.equals("wings")){
            System.out.println("""
                    Flavor of Wings:
                    Buffalo Wings
                    BBQ Wings
                    Garlic Parmesan Wings
                    Hot Honey Wings
                    """);
            String wingFlavor= sc.nextLine();

            sides.add(wingFlavor);

        }
        if(side.equals("garlic knots")){
            sides.add("Garlic Knots");
        }
        System.out.println("""
                    Would you like to order any drinks
                    Yes -> takes you to the Drink menu
                    No -> take you back to HomeScreen""");
        String menuSwitch = sc.nextLine().toLowerCase().trim();
        switch (menuSwitch.toLowerCase()) {
            case "yes" -> SidesScreen.drinkSize();
            case "no" -> HomeScreen.menuScreen();
        }

        return sides;
    }

    public static String drinkSize(){
        System.out.println("""
                What size drink would you like
                Small
                Middle
                Large
                """);
        String drinkSize = sc.nextLine();

        drinkFlavor();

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
        String drink = sc.nextLine();

        HomeScreen.menuScreen();

        return drink;
    }
}
