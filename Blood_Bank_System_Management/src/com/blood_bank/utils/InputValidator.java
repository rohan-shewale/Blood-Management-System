package com.blood_bank.utils;

// This is the Validator class which is used to check inputs are in proper way or not. Instead of Exception.

public class InputValidator {
	public static boolean nameValidator(String name) {
		int flag = 0;
		for (int i = 0; i < name.length(); i++) {
			char ch = name.charAt(i);
			if (Character.isLetter(ch) || ch == ' ' || ch == '.') {
				flag = 1;
			} else {
				flag = 0;
				break;
			}
		}
		if (flag == 1) {
			return true;
		}
		return false;
	}

	public static boolean phoneValidator(String num) {
		int flag = 0;
		for (int i = 0; i < num.length(); i++) {
			char ch = num.charAt(i);
			if (!Character.isLetter(ch) && num.length() == 10) {
				flag = 1;
			} else {
				flag = 0;
				break;
			}
		}
		if (flag == 1) {
			return true;
		}
		return false;
	}

	public static boolean groupValidator(String num) {
		int flag = 0;
		if (num.length() < 4) {
			for (int i = 0; i < num.length(); i++) {
				char ch = num.charAt(i);
				if (ch == 'A' || ch == 'B' || ch == '+' || ch == 'O' || ch == '-') {
					flag = 1;
				} else {
					flag = 0;
					break;
				}
			}
		}
		if (flag == 1) {
			return true;
		}
		return false;
	}

	public static boolean ageValidator(int age) {
		int flag = 0;
		if (age > 18 && age < 55) {
			return true;
		}
			return false;
	}
	
	public static boolean quantityValidator(int quantity) {
		int flag = 0;
		if (quantity <= 350 && quantity >= 100) {
			return true;
		}
		return false;
	}
}