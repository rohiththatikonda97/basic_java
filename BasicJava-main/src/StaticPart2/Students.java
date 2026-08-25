package StaticPart2;

import java.util.ArrayList;

public class Students {
	
	
	int stdid;   //instance
	String stdname; //instance
	int stdmarks; //instance
	static String stdcourse;
			 
	void studentdata()
	{
		System.out.println("The Student ID is : " +stdid);
		System.out.println("The Student Name is : " +stdname);
		System.out.println("The Student Marks : " +stdmarks);
		System.out.println("The Student Opted Course is : " +stdcourse);
	}

	public static void main(String[] args) {
		System.out.println("-------With Object S without any students-------");
		Students S = new Students();
		S.studentdata();
		
		stdcourse = "Java Full Stack"; 
		
		System.out.println("--------With Object S1 with  student info------");
		Students S1  = new Students();
		S1.stdid = 12456;
		S1.stdname = "Jyothi";
		S1.stdmarks = 450;
		S1.studentdata();
		
		System.out.println("--------With  Object S2 with  student info------");
		Students S2  = new Students();
		S2.stdid = 7788;   //7788 is for S2
		S2.stdname = "Suresh";   //Suresh is for S3
		S2.stdmarks = 883;  //883 is for S2
		S2.studentdata();
		
		System.out.println("--------With  Object S3 with  student info------");
		Students S3  = new Students();
		S3.stdid = 7788;     //7788 is for S3
		S3.stdname = "Suresh"; //Suresh is for S3
		S3.stdmarks = 883;  //883 is for S3
		S3.studentdata();
		
		System.out.println("---Here S3 student wants to change the course rom Java Full Stack to Python Full Stack");
		
		S3.stdcourse = "PYTHON FULL STACK";
		
		System.out.println("-------After S3 Stdcourse change-------");
		
		S1.studentdata();
		S2.studentdata();
		S3.studentdata();
	
		
		
		
	}

}
