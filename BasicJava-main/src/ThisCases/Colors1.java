package ThisCases;

public class Colors1 {

	String H = "Please Help";
	
	Colors1(String m)
	{
		this();  //calls default constructor
		System.out.println("Hai I am One String Parameterized Constructor");
		this.brown();  //calling the method
		System.out.println("Hai I am saying : " +this.H);
	}

	public static void main(String[] args) {
		new Colors1("Hello");
	}
	
	Colors1()
	{
		System.out.println("Hai I am Default Constructor");
	}
	
	void brown()
	{
		System.out.println("Hai I am Brown Method");
	}

}
