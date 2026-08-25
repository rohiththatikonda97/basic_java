package MethodCategories;

public class MWRMWOP6 {
	
	int calculate()   
	{
		int h = 15;
		int k = 73;
		String w = "Walking";
		System.out.println("The Sum of H and K is : " +(h+k));
		return h-k;
		//return k;   //Unreachable code
	}

	public static void main(String[] args) {
		MWRMWOP6 M = new MWRMWOP6();
	   System.out.println("The Difference of H and K is : " +M.calculate()); //first method calls and second prints the return value

	}

}
