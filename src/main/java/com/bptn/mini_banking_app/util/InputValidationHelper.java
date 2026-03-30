package com.bptn.mini_banking_app.util;

import java.util.Scanner;
import com.bptn.mini_banking_app.ui.Colors;

public class InputValidationHelper {
	Scanner scanner = new Scanner(System.in);
	public static double getValidDouble(Scanner scanner, String message) {
	    while (true) {
	        System.out.print(message);
	        try {
	            double value = Double.parseDouble(scanner.nextLine());
	            if (value > 0) return value;

	            System.out.println(Colors.RED + "Amount must be greater than 0." + Colors.RESET);
	        } catch (NumberFormatException e) {
	            System.out.println(Colors.RED + "Invalid input! Please enter a valid amount." + Colors.RESET);
	        }
	    }
	}

}
