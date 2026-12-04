package com.pluralsight.ui;

import com.pluralsight.utils.Colors;

//!The PAPA PIZZERIA banner in red
public class Banner {
    //?The rows for the word PAPA
    private static final String[] PAPA = {
            " ____      _     ____      _    ",
            "|  _ \\    / \\   |  _ \\    / \\   ",
            "| |_) |  / _ \\  | |_) |  / _ \\  ",
            "|  __/  / ___ \\ |  __/  / ___ \\ ",
            "|_|    /_/   \\_\\|_|    /_/   \\_\\"
    };

    //?The rows for the word PIZZERIA
    private static final String[] PIZZERIA = {
            " ____   ___  _____  _____  _____  ____   ___      _    ",
            "|  _ \\ |_ _||__  / |__  / | ____|  _ \\ |_ _|   / \\   ",
            "| |_) | | |   / /     / /  |  _|  | |_) | | |   / _ \\  ",
            "|  __/  | |  / /_   / /_  | |___ |  _ <  | |  / ___ \\ ",
            "|_|    |___|/____| /____| |_____||_| \\_\\|___|/_/   \\_\\"
    };

    //!Shows both words at once
    public static void show() {
        printRows(PAPA);
        System.out.println();
        printRows(PIZZERIA);
        System.out.println();
    }

    //!Prints each row of a word in red
    private static void printRows(String[] rows) {
        for (String row : rows) {
            System.out.println(Colors.RED + row + Colors.RESET);
        }
    }
}
