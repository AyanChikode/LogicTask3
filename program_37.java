package com.LogicTask3;
import java.util.Scanner;
public class program_37 {
	public static void main (String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Number :");
		int num = sc.nextInt();
		
		int a = 0;
		int b = 1;
		
		for(int i = 1 ; i <= num; i++) {
			System.out.println(a + " ");
			
			int next = a + b;
			a = b ;
			b = next;
		}
	}
}
