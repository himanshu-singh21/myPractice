package javalearning;

import java.util.Scanner;

public class UserInputScannerclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter any number:");
		Scanner sc =new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println(n%2==0? "Even" : "Odd");
		System.out.println("Enter any String:");
		char p = sc.next().charAt(1);
		System.out.println("Char at 1st index is: "+p);
	}

}
