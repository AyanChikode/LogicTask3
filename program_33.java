package com.LogicTask3;
import java.util.Scanner;
public class program_33 {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number for table:");
		int num = sc.nextInt();
		
		for(int i = 1 ; i <= 10; i++) {
			System.out.println(+(num * i));
			
		}
		
	}
}
