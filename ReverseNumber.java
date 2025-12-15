package com.java.coding.ques;

import java.util.Scanner;

/**
 * Write a Java program to check reverse of a number.
 * 
 * @author Tarun
 */
public class ReverseNumber {
	public static void main(String[] args) {
		// get scanner class object
		Scanner sc = new Scanner(System.in);
		// read inputs
		System.out.println("Enter any number: ");
		int number = sc.nextInt();
		// call the method
		System.out.print("Reverse number: " + reverseNumber(number));
		// close scanner class object
		sc.close();
	}

	private static int reverseNumber(int number) {
		int reverse = 0, remainder;
		while (number > 0) {
			remainder = number % 10;
			number = number / 10;
			reverse = reverse * 10 + remainder;
		}
		return reverse;
	}
}