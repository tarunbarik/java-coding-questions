package com.java.coding.ques;

import java.util.Scanner;

/**
 * Write a program to print the Fibonacci series up to a given number.
 * 
 * @author Tarun
 */
public class FibonacciSeries {

	public static void main(String[] args) {
		// get scanner class object
		Scanner sc = new Scanner(System.in);
		// read inputs
		System.out.print("Enter any number: ");
		int num = sc.nextInt();
		int first = 0;
		int second = 1;
		System.out.print("Fibonacci Series: " + first + " " + second + " ");
		// process the logic
		for (int i = 2; i < num; i++) {
			int next = first + second;
			System.out.print(next + " ");
			first = second;
			second = next;
		}
		// close scanner class object
		sc.close();
	}

}