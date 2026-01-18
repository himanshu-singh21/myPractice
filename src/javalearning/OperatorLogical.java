package javalearning;

public class OperatorLogical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//&& and &
		System.out.println(true&&false);
		System.out.println(false&&true);
		System.out.println(false&false);
		
		int x=20;
		System.out.println((20>30)&&(x++<30));
		System.out.println(x);
		System.out.println((20>30)&(x++<30));
		System.out.println(x);
		System.out.println((20<30)&&(x++<30));
		System.out.println(x);
	}

}
