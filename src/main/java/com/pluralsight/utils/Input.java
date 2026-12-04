package com.pluralsight.utils;

import java.util.ArrayList;
import java.util.List;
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

    //!Shows a numbered menu in a box
    public static void printMenu(String title, String... options) {
        printMenuWithZero(title, null, options);
    }

    //!Shows a numbered menu in a box, with a 0 choice at the bottom
    public static void printMenuWithZero(String title, String zeroLabel, String... options) {
        //?The lines inside the box, starting with the title
        List<String> lines = new ArrayList<>();
        lines.add(title);
        for (int i = 0; i < options.length; i++) {
            lines.add((i + 1) + ") " + options[i]);
        }
        //?Adding the 0 choice if there is one
        if (zeroLabel != null) {
            lines.add("0) " + zeroLabel);
        }
        printBox(lines.toArray(new String[0]));
    }

    //!Draws a box around the lines
    public static void printBox(String... lines) {
        //?Find the longest line so the box fits it
        int width = 0;
        for (String line : lines) {
            width = Math.max(width, line.length());
        }

        //?Top border, then each line, then the bottom border
        String border = "═".repeat(width + 2);
        System.out.println(Colors.YELLOW + "╔" + border + "╗" + Colors.RESET);
        //?The first line is the title in yellow, the rest are options in white
        for (int i = 0; i < lines.length; i++) {
            String textColor = (i == 0) ? Colors.YELLOW : Colors.WHITE;
            String line = lines[i];
            System.out.println(Colors.YELLOW + "║ " + textColor + line + " ".repeat(width - line.length())
                    + Colors.YELLOW + " ║" + Colors.RESET);
        }
        System.out.println(Colors.YELLOW + "╚" + border + "╝" + Colors.RESET);
    }
}
