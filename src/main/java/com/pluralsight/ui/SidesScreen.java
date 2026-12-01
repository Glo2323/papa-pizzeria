package com.pluralsight.ui;

import com.pluralsight.models.Drinks;
import com.pluralsight.models.GarlicKnots;
import com.pluralsight.models.Wings;

import java.util.List;
import java.util.Scanner;

public class SidesScreen {
    private Wings wings;
    private GarlicKnots garlicKnots;
    private Drinks drinks;
    private static List<String> sides;

    static Scanner sc = new Scanner(System.in);

    public static void addingSides(){
        System.out.println("""
                Select Side
                Wings
                Garlic Knots
                """);

        String side = sc.nextLine();

        if(side.equals("Wings")){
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
        if(side.equals("Garlic Knots")){
            sides.add("Garlic Knots");
        }
    }
}
