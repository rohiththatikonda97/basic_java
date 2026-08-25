package DataTypes;

public class LongClass1 {

	public static void main(String[] args) {
		// range: -9223372036854775808 to 9223372036854775807
		
		long c = 23;
		//long u = 3014592169;  //The literal 3014592169 of type int is out of range
		long u = 3014592169L; 
		//long w = 3113188967; //The literal 3113188967 of type int is out of range 
		long w = 3113188967L;
		//long r = 9223372036854775808L;  //The literal 9223372036854775808L of type long is out of range
		long h = 561l;
		
		
		
		System.out.println(c);
		System.out.println(u);
		System.out.println(w);
		System.out.println(h);
		

	}

}
