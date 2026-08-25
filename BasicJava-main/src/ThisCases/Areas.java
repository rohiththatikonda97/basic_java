package ThisCases;

public class Areas {
	String P = "Pentagon";
	Areas()
	{
		this(3);
		System.out.println("Hai I am Default Constructor");
		this.circle();
		System.out.println("Quadilaterals with Five sides called as : " +this.P);
	}
	
	Areas(int e)
	{
		this(8, 2);
		System.out.println("The Area of Square is : " +(e*e));
	}
	
	Areas(int w, int n)
	{
		this(90, -5, -32);
		System.out.println("The Area of Rectangle is : " +(w*n));
	}
	
	Areas(int h, int x, int j)
	{
		System.out.println("The Sum of H, X and J is : " +(h+x+j));
	}

	public static void main(String[] args) {
		new Areas();

	}
	
	void circle()
	{
		System.out.println("The Area of Circle is 3.14 * Radius * Radius");
	}

}
