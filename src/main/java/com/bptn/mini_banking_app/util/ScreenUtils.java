package com.bptn.mini_banking_app.util;

public class ScreenUtils {

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void pause() {
        try {
            System.out.println("\nPress ENTER to continue...");
            System.in.read();
        } catch (Exception e) {
        }
    }

}
