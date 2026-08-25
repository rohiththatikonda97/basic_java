package ConstructorsPack;

public class Rainbow {
	
	
	Rainbow()
	{
		System.out.println("Hai I am White in Color");
	}

	public static void main(String[] args) {
		Rainbow R = new Rainbow();   //object created
		R.purple();
		R.purple();
		R.purple();
		R.purple();
		
	}
	
	void purple()
	{
		System.out.println("Hai I am Purple in Color");
	}

}
