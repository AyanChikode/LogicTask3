package com.LogicTask3;
import java.util.Scanner;
public class program_38 {
	public static void main (String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the digit :");
		int num = sc.nextInt();
		
		int sum = 0 ;
		for (; num != 0; num =num /10) {
			int digit = num % 10 ;
			sum = sum + digit ;
			
		}
		System.out.println("Sum of Digit =" + sum);
	}
}
