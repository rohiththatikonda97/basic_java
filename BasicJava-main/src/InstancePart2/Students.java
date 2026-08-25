package InstancePart2;

import java.util.ArrayList;

public class Students {
	
	
	int stdid;   //instance
	String stdname; //instance
	int stdmarks; //instance
	
	
		 
	void studentdata()
	{
		System.out.println("The Student ID is : " +stdid);
		System.out.println("The Student Name is : " +stdname);
		System.out.println("The Student Marks : " +stdmarks);
	}

	public static void main(String[] args) {
		System.out.println("-------With Object S without any students-------");
		Students S = new Students();
		S.studentdata();
		
				
		System.out.println("--------With Object S1 with  student info------");
		Students S1  = new Students();
		S1.stdid = 456;
		S1.stdid = 12456;
		S1.stdname = "SaiSurya";
		S1.stdname = "Jyothi";
		S1.stdmarks = 912;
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
		
		System.out.println("---Here S2 student name wants to change from Suresh to Suresh Babu");
		
		S2.stdname = "Suresh Babu";
		
		System.out.println("----After S2 Student name change----");
		S1.studentdata();
		S2.studentdata();
		S3.studentdata();
		
		
		
	}

}
