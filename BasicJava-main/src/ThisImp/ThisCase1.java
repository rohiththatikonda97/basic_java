package ThisImp;

public class ThisCase1 {
	
	String H = "Horse";
	
	void camel()
	{
		System.out.println("Hai I am Camel Method");
	}
	
	ThisCase1()
	{
		System.out.println("Hai I am a Default Constructor");
		this.camel();
		System.out.println("In Constructor --> Here H stands for : " +this.H);
	}
	
	void forest()
	{
		System.out.println("Hai I am Forest Method");
		System.out.println("In Method --> H stands for : " +this.H);
		this.camel();
	}

	public static void main(String[] args) {
		ThisCase1 T = new ThisCase1();
		System.out.println("--------------------------------------------------------");
		T.forest();

	}

}
