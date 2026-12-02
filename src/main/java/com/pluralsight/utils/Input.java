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
}
