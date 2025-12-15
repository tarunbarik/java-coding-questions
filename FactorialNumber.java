package com.java.coding.ques;

import java.util.Scanner;

/**
 * Write a function to find the factorial of a given number using recursion.
 * 
 * @author Tarun
 */
public class FactorialNumber {

	public static void main(String[] args) {
		// get scanner class object
		Scanner sc = new Scanner(System.in);
		// read inputs
		System.out.print("Enter any number: ");
		int num = sc.nextInt();
		// call method
		int factorial = findFactorial(num);
		System.out.println("Factorial of number: " + factorial);
		// close scanner class object
		sc.close();

	}

	private static int findFactorial(int num) {
		if (num == 0 || num == 1) {
			return 1;
		}
		return num * findFactorial(num - 1);

	}
}