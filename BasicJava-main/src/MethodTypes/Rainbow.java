package MethodTypes;

public class Rainbow {
	
	String V = "Violet";  //instance variable
	static String R = "Red";  //static variable
	
	void indigo()
	{
		System.out.println("Hai I am INDIGO - Non-Static Method");
		System.out.println("Here V stands for : " +V);
		System.out.println("Here R in Non-Static Method : " +R);
	}

	public static void main(String[] args) {
		//System.out.println("Here V stands for : " +V);  //Cannot make a static reference to the non-static field V
		Rainbow B = new Rainbow();
		B.indigo();
		yellow();
	}
	
	
	static void yellow()
	{
		System.out.println("Hai I am YELLOW - Static Method");
		System.out.println("Here R in Static Method : " +R);
	}

}
