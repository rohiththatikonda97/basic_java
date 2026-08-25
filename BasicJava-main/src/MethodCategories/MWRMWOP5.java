package MethodCategories;

public class MWRMWOP5 {
	
	int calculate()   
	{
		int h = 15;
		int k = 73;
		String w = "Walking";
		System.out.println("The Sum of H and K is : " +(h+k));
		return h;
		//return k;   //Unreachable code
	}

	public static void main(String[] args) {
		MWRMWOP5 M = new MWRMWOP5();
	   System.out.println(M.calculate()); //first method calls and second prints the return value

	}

}
