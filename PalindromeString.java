package com.java.coding.ques;

import java.util.Scanner;

/**
 * Implement a function to check if a string is a palindrome.
 * 
 * @author Tarun
 */
public class PalindromeString {

	public static void main(String[] args) {
		// get scanner class object
		Scanner sc = new Scanner(System.in);
		// read inputs
		System.out.print("Enter any string: ");
		String str = sc.next();
		// call method
		checkPalindrome(str);
		// close the scanner class object
		sc.close();
	}

	private static String checkPalindrome(String str) {
		String reverse = "";
		int length = str.length();
		for (int i = length - 1; i >= 0; i--) {
			reverse = reverse + str.charAt(i);
		}
		if (reverse.equalsIgnoreCase(str)) {
			System.out.println("String is Palindrome!");
		} else {
			System.out.println("String is not Palindrome!");
		}
		return reverse;
	}

}