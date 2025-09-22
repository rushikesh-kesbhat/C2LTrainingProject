package com.c2lbiz.operations;

import java.util.Scanner;

public class InputValidator {
	public static String validateInput(String input) {
		while (!input.matches("[a-zA-Z]+")) {
			System.out.println("Invalid input. Please enter only characters:");
			Scanner sc = new Scanner(System.in);
			input = sc.nextLine();
		}
		return input;
	}

	public static String validateNumber(String input) {
		while (!input.matches("\\d+")) {
			System.out.println("Invalid input. Please enter only digits:");
			Scanner sc = new Scanner(System.in);
			input = sc.nextLine();
		}
		return input;
	}

	public static String validateEmail(String input) {
		while (!input.matches("^[\\w-\\.]+@[\\w-\\.]+\\.[a-z]{2,4}$")) {
			System.out
					.println("Invalid email address. Please enter a valid email:");
			Scanner sc = new Scanner(System.in);
			input = sc.nextLine();
		}
		return input;
	}

}
