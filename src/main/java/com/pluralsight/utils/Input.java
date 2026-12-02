package com.pluralsight.utils;

import java.util.Scanner;

//!Shared input helpers, every screen reads through here
public class Input {
    //?One Scanner for the whole app
    private static final Scanner sc = new Scanner(System.in);

    //*Reading a line of text
    public static String readLine() {
        return sc.nextLine();
    }

    //*Reading a whole number
    public static int readInt() {
        int number = sc.nextInt();
        sc.nextLine();
        return number;
    }

    //*Reading yes or no, true means yes
    public static boolean readYesNo() {
        String answer = sc.nextLine().trim();
        return answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y");
    }

    //!Reads a menu number and asks again if it is not in range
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

    //!Shows a numbered menu
    public static void printMenu(String title, String... options) {
        System.out.println(title);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
    }
}
