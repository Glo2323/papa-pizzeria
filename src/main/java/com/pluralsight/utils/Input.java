package com.pluralsight.utils;

import java.util.Scanner;

public class Input {
    //?One shared Scanner so every screen reads from the same place
    private static final Scanner sc = new Scanner(System.in);

    //*Reading a full line of text from the user
    public static String readLine() {
        return sc.nextLine();
    }

    //*Reading a whole number and clearing the leftover newline
    public static int readInt() {
        int number = sc.nextInt();
        sc.nextLine();
        return number;
    }

    //*Reading a yes/no answer, true means yes
    public static boolean readYesNo() {
        String answer = sc.nextLine().trim();
        return answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y");
    }

    //*Reading a menu number and asking again until it is in range
    public static int readChoice(int min, int max) {
        while (true) {
            String answer = sc.nextLine().trim();
            try {
                int choice = Integer.parseInt(answer);
                if (choice >= min && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                //?Not a number, so the message below is shown
            }
            System.out.println("Please type a number from " + min + " to " + max + ".");
        }
    }

    //*Showing a numbered menu like 1) Chicken, 2) Bacon
    public static void printMenu(String title, String... options) {
        System.out.println(title);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
    }
}
