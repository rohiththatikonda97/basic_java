package ConstructorsTypes;

public class Animals {
	
	Animals()
	{
		System.out.println("Hai I am Default Constructor");
	}

	public static void main(String[] args) {
		new Animals("Tiger", 7);
		new Animals(80, "Human");
	}
	
	Animals(int h)
	{
		System.out.println("Hai I am Zebra and Lega I have : " +h);
	}
	
	Animals(String j)
	{
		System.out.println("Hai I am King of the Jungle and My Name is : " +j);
	}
	
	Animals(String a , int b)
	{
		System.out.println("Hai All, my name is : " +a +" , Kids I have are : " +b) ;
	}
	
	Animals(int x , String y)
	{
		System.out.println("Hai All, my running speed is : " +x +" , I run faster than  : " +y) ;
	}

}
