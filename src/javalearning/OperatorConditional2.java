package javalearning;

import java.util.Scanner;

public class OperatorConditional2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Find biggest of two number");
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Input 1 in numbers");
		int n = sc.nextInt();
		System.out.println("Enter Input 2 in numbers");
		int p = sc.nextInt();
		int big = n>p? n:p;
		System.out.println("Biggest Number is : "+big);
	}

}
