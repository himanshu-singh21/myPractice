package javalearning;

import java.util.Scanner;

public class FlowControlStatement_ifElseCondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Please enter Number");
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		System.out.println("Number is "+x);
		if (x%2==0)
		{
			System.out.println("This is even Number");
		}
		else {
		System.out.println("This is odd Number");
		}
		System.out.println("-------------------------");
	
	}
	
	

}
