package com.LogicTask3;

import java.util.Scanner;

public class program_31 {
	public static void main(String [] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		int original = num;
		int reverse = 0;
		
		for (original = num ; num > 0 ; num = num /10) {
			int rem = num % 10;
			reverse = reverse * 10 + rem ;
		}
		if(reverse == original) {
			System.out.println("Number is palindrome:"+original);
		}
		else {
			System.out.println("Number is not palindrome"+original);
		}
	}
}
