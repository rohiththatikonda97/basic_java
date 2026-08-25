package MethodCategories;

public class MWORMWP3 {
	
	void studentdata(int stdid , String stdname, float stdmarks, String grade, int stdage)   
	{
		System.out.println("We are Checking Student Data");
		System.out.println("The Sum of data " +(stdid+stdmarks+stdage));
	}
	
	

	public static void main(String[] args) {
		MWORMWP3 B = new MWORMWP3();
		B.studentdata(34, "Kiran", 61, "First", 21);
		
		
		
		
		
		

	}

}
