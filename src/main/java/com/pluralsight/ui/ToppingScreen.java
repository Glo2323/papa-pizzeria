package com.pluralsight.ui;

import com.pluralsight.models.Meat;
import com.pluralsight.models.Topping;

import java.util.List;
import java.util.Scanner;

public class ToppingScreen {
        private List<Topping> selectedToppings;
        private static List<String> selectedMeats;
        static Scanner sc = new Scanner(System.in);

        public static void addTopping() {

            boolean selectingMeat = true;
            while (selectingMeat) {
                System.out.println("""
                        What type of meat would you like?
                        Chicken
                        Bacon
                        Steak
                        Sausage
                        Pepperoni
                        (Please select 1 at a time, Once done selecting type X)""");
                String meat = sc.nextLine();
                if (meat.equalsIgnoreCase("X")) {
                    selectingMeat = false;
                }
                selectedMeats.add(meat);
                System.out.println("Would you like extra " + meat + "? (Yes or No)");
                String extra = sc.nextLine();
                if (extra.equalsIgnoreCase("Yes")) {
                    Topping.isExtra(meat);
                }


                System.out.println("""
                        What type of meat would you like?
                        Chicken
                        Bacon
                        Steak
                        Sausage
                        Pepperoni
                        (Please select 1 at a time, Once done selecting type X)""");
                String meat2 = sc.nextLine();
                if (meat2.equalsIgnoreCase("X")) {
                    selectingMeat = false;
                }
                selectedMeats.add(meat2);
                System.out.println("Would you like extra " + meat2 + "? (Yes or No)");
                String extra2 = sc.nextLine();
                if (extra.equalsIgnoreCase("Yes")) {
                    Topping.isExtra(meat2);
                }


                System.out.println("""
                        What type of meat would you like?
                        Chicken
                        Bacon
                        Steak
                        Sausage
                        Pepperoni
                        (Please select 1 at a time, Once done selecting type X)""");
                String meat3 = sc.nextLine();
                if (meat3.equalsIgnoreCase("X")) {
                    selectingMeat = false;
                }
                selectedMeats.add(meat3);
                System.out.println("Would you like extra " + meat3 + "? (Yes or No)");
                String extra3 = sc.nextLine();
                if (extra.equalsIgnoreCase("Yes")) {
                    Topping.isExtra(meat3);
                }
            }


        }

}
