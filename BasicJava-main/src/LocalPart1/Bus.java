package LocalPart1;

public class Bus {
	void tyres()
	{
		String color = "Black";   //local variable
		System.out.println("Hai I am Tyres Method");
		System.out.println(color);
	}

	public static void main(String[] args) {
		System.out.println("Hai I am Main Method");
		System.out.println("---------------------------------------");
		Bus W = new Bus();
		W.tyres();    //calling the method
		System.out.println("---------------------------------------");
		System.out.println(W.r);    //accessing the variable
		System.out.println("---------------------------------------");
		W.engine();
	}
	
	int r = 897;   //instance variable
	
	void engine()
	{
		String color = "White"; 
		System.out.println(color);
		System.out.println("Hai I am Engine Method");		
	}
}
