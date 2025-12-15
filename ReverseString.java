package com.java.coding.ques;

import java.util.Scanner;

/**
 * Write a Java program to check reverse of a string.
 * 
 * @author Tarun
 */
public class ReverseString {
	public static void main(String[] args) {
		// get scanner class object
		Scanner sc = new Scanner(System.in);
		// read inputs
		System.out.print("Enter any string: ");
		String input = sc.nextLine();
		// method call
		reverseString(input);
		// close scanner class object
		sc.close();
	}

	private static void reverseString(String input) {
		String reverse = "";
		int length = input.length();
		for (int i = length - 1; i >= 0; i--) {
			reverse = reverse + input.charAt(i);
		}
		System.out.println("Reverse of string is: " + reverse);
	}
}