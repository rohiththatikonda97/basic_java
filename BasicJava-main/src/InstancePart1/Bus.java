package InstancePart1;

public class Bus {
	
	void tyres()
	{
		System.out.println("Hai I am Tyres Method");		
	}

	public static void main(String[] args) {
		System.out.println("Hai I am Main Method");
		Bus W = new Bus();
		W.tyres();
		System.out.println(W.r);
		
	}
	
	int r = 897;   //instance variable
	
	void engine()
	{
		System.out.println("Hai I am Engine Method");		
	}

}
