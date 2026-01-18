package javalearning;

import java.util.Scanner;

public class OperatorConditional3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Find biggest of three number ");
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Input 1 in numbers");
		int n = sc.nextInt();
		System.out.println("Enter Input 2 in numbers");
		int p = sc.nextInt();
		System.out.println("Enter Input 3 in numbers");
		int q = sc.nextInt();
		int big = n>p? n:p;
		int big2 = big>q? big:q;
		System.out.println("Biggest Number is : "+big2);
		
		//int biggest = (n>p?n:p)>q?(n>p?n:p):q; --Logic in one line
	}
	}
