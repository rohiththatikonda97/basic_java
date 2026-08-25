package ThisImp;

public class ThisCase2 {
	
	ThisCase2()
	{
		System.out.println("Hai I am Default Constructor");
	}
	
	void rainbow()
	{
		System.out.println("Hai I am Rainbow Method");
		//this(); //Constructor call must be the first statement in a constructor
	}
	
	ThisCase2(int h)
	{
		this();
		System.out.println("Hai Iam one int parameterized constructor");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
