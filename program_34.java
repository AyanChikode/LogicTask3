package com.LogicTask3;

import java.util.Scanner;

public class program_34 {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		int original = num;
		int sum = 0;
		for (original = num; num > 0; num = num / 10) {
			int rem = num % 10 ;
			sum = sum + (rem * rem * rem );
		}
		if(sum == original ) {
			System.out.println("Number is armstrong:"+original);
		}
		else {
			System.out.println("Number is Not armstrong:"+original);
		}
	}

}
