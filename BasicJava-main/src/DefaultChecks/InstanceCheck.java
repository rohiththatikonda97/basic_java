package DefaultChecks;

public class InstanceCheck {
	
	int h;
	String u;
	boolean r;
	float w;
	char q;
	byte a;
	double x;
	
	void hero()
	{
		System.out.println("The Value of int H is : " +h);
		System.out.println("The Value of String U is : " +u);
		System.out.println("The Value of Boolean R is : " +r);
		System.out.println("The Value of Float W is : " +w);
		System.out.println("The Value of Char Q is : " +q);
		System.out.println("The Value of Byte A is : " +a);
		System.out.println("The Value of Double X is : " +x);
	}

	public static void main(String[] args) {
		InstanceCheck I = new InstanceCheck();
		I.hero();

	}

}
