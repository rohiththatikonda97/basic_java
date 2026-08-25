package MethodCategories;

public class MWRMWOP4 {
	
	String calculate()   //String is a returntype with String value and without parameters
	{
		int h = 15;
		int k = 73;
		String w = "Walking";
		System.out.println("The Sum of H and K is : " +(h+k));
		return w;
	}

	public static void main(String[] args) {
		MWRMWOP4 M = new MWRMWOP4();
	   System.out.println(M.calculate()); //first method calls and second prints the return value

	}

}
