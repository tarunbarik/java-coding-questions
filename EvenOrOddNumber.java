package com.java.coding.ques;

import java.util.Scanner;

/**
 * Write a Java program to check if a number is even or odd.
 * 
 * @author Tarun
 */
public class EvenOrOddNumber {

	public static void main(String[] args) {
		// get scanner class object
		Scanner sc = new Scanner(System.in);
		// read inputs
		System.out.print("Enter any number: ");
		int num = sc.nextInt();

		// process the logic
		String result = (num % 2 == 0) ? "even" : "odd";
		System.out.println(num + " is " + result);

		// close scanner class object
		sc.close();
	}

}