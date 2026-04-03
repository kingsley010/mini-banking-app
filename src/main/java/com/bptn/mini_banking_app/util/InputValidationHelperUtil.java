package com.bptn.mini_banking_app.util;

import java.util.Scanner;
import com.bptn.mini_banking_app.ui.ColorsUI;

public class InputValidationHelperUtil {
	Scanner scanner = new Scanner(System.in);
	public static double getValidDouble(Scanner scanner, String message) {
	    while (true) {
	        System.out.print(message);
	        try {
	            double value = Double.parseDouble(scanner.nextLine());
	            if (value > 0) return value;

	            System.out.println(ColorsUI.RED + "Amount must be greater than 0." + ColorsUI.RESET);
	        } catch (NumberFormatException e) {
	            System.out.println(ColorsUI.RED + "Invalid input! Please enter a valid amount." + ColorsUI.RESET);
	        }
	    }
	}
	
	public static double getValidInput(Scanner scanner, String message) {
	    while (true) {
	        System.out.print(message);
	        try {
	            int value = Integer.parseInt(scanner.nextLine());
	            if (value > 0) return value;

	            System.out.println(ColorsUI.RED + "Amount must be greater than 0." + ColorsUI.RESET);
	        } catch (NumberFormatException e) {
	            System.out.println(ColorsUI.RED + "Invalid input! Please enter a valid amount." + ColorsUI.RESET);
	        }
	    }
	}

}
