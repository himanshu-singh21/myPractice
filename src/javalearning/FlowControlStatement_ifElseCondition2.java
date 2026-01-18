package javalearning;

import java.util.Scanner;

public class FlowControlStatement_ifElseCondition2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter any Year in YYYY format:");
		int year = sc.nextInt();
		System.out.println("Your year is : "+year);
		if ((year%4==0&&year%100!=0)||year%400==0)
		{
				System.out.println("This is Leap Year");
		}
		else 
		{
		System.out.println("This is Not a Leap year, Enjoy your 365 days :)");
		}
		System.out.println("-------------------------");
	}
	
	

}
