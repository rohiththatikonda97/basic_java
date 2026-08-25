package MethodCases;

public class Animals {
	
	void tiger()
	{
		fox();
		System.out.println("Hai I am Non-Static --> Tiger Method");   //4
	}

	public static void main(String[] args) {
		panda();
		Animals A = new Animals();
		System.out.println("Hai All I am Main Method");     //2 
		A.dog();
	}
	
	static void fox()
	{
		System.out.println("Hai I am Static --> Fox Method");   //3
	}
	
	void dog()
	{
		tiger();
		System.out.println("Hai I am Non-Static --> Dog Method");     //5
	}
	
	static void panda()
	{
		System.out.println("Hai I am Static --> Panda Method");    //1
		//dog();
	}

}
