package MethodCategories;

public class MWRMWOP2 {
	
	int calculate()   //int is a returntype with int value and without parameters
	{
		int h = 15;
		int k = 73;
		System.out.println("The Sum of H and K is : " +(h+k));
		return h;
	}

	public static void main(String[] args) {
		MWRMWOP2 M = new MWRMWOP2();
		System.out.println(M.calculate()); //first method calls and second prints the return value

	}

}
