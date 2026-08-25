package DefaultChecks;

public class StaticCheck {
	
	static int h;
	static String u;
	static boolean r;
	static float w;
	static char q;
	static byte a;
	static double x;
	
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
		StaticCheck I = new StaticCheck();
		I.hero();

	}

}
