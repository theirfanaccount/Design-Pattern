package com.irfan.utility;

import java.util.Scanner;

// Shared console input methods used by every operation class
public class InputHelper {

	private final Scanner scan;

	public InputHelper(Scanner scan) {
		this.scan = scan;
	}

	public String readText(String prompt) {
		System.out.println(prompt);
		return scan.nextLine().trim();
	}

	public int readInt(String prompt) {
		while (true) {
			try {
				return Integer.parseInt(readText(prompt));
			} catch (NumberFormatException e) {
				System.out.println("Please enter a whole number.");
			}
		}
	}

	public double readDouble(String prompt) {
		while (true) {
			try {
				return Double.parseDouble(readText(prompt));
			} catch (NumberFormatException e) {
				System.out.println("Please enter a number like 4.5");
			}
		}
	}

	public boolean readBoolean(String prompt) {
		while (true) {
			String answer = readText(prompt).toLowerCase();
			if (answer.equals("yes") || answer.equals("y")) {
				return true;
			}
			if (answer.equals("no") || answer.equals("n")) {
				return false;
			}
			System.out.println("Please type yes or no.");
		}
	}
}
