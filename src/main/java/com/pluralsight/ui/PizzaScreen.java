package com.pluralsight.ui;

import com.pluralsight.models.Pizza;

import java.util.Scanner;

public class PizzaScreen {
        static Scanner sc = new Scanner(System.in);

    public static void order(){

        try {
            //*Creating my menu screen so
            boolean menuRunning = true;
            while (menuRunning) {

                System.out.println("What size Pizza would you like to order?(10', 12', 14') " );

                int size = sc.nextInt();


            }





        }
        catch (Exception e) {
            System.out.println("Error!! " + e.getMessage());
        }


    }

}
