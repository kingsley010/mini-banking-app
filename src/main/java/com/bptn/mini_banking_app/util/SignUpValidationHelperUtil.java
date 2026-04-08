package com.bptn.mini_banking_app.util;

public class SignUpValidationHelperUtil {

	public static boolean isValidName(String name) {
	    return name != null && name.matches("^[A-Za-z]+$");
	}
	
	public static boolean isValidPin(String pin) {
	    return pin != null && pin.matches("^\\d{4}$");
	}
	
}
