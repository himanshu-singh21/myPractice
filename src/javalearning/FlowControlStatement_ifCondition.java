package javalearning;

public class FlowControlStatement_ifCondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int x =10;
		System.out.println("X = "+x);
		if (x<20)
		{
			System.out.println("Inside if block of X");
			x=x+30;
		}
		System.out.println("Outside if block of X");
		System.out.println("X = "+x);
		System.out.println("-------------------------");
		
		int z =10;
		System.out.println("Z = "+x);
		if (z>20)
		{
			System.out.println("Inside if block of Z");
			z=z+30;
		}
		System.out.println("Outside if block of Z");
		System.out.println("Z = "+z);
	}
	
	

}
