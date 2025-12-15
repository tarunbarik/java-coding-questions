package com.java.coding.ques;

import java.util.Scanner;

/**
 * Write a program to find the sum of two numbers entered by the user.
 * 
 * @author Tarun
 */
public class SumOfTwoNumbers {

	public static void main(String[] args) {
		// get scanner class object
		Scanner sc = new Scanner(System.in);
		// read inputs
		System.out.print("Enter the first number: ");
		int num1 = sc.nextInt();
		System.out.print("Enter the second number: ");
		int num2 = sc.nextInt();

		// sum of two numbers
		int sum = num1 + num2;
		System.out.println("Sum of Two numbers: " + sum);

		// close scanner class object
		sc.close();
	}

}