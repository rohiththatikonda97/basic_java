package ConstructorsPack;

public class Rainbow1 {
	
	
	Rainbow1()
	{
		System.out.println("Hai I am White in Color");
		purple();
		System.out.println("P Stands for : " +P);
	}

	String P = "Pink";
	public static void main(String[] args) {
		new Rainbow1();   //object created
				
	}
	
	void purple()
	{
		System.out.println("Hai I am Purple in Color");
	}

}
