package ThisPack;

public class Family2 {
		
	int marks = 95;   //instance variable
	
	void marksdata()
	{
		int marks = 39;  //local variable
		System.out.println("The Instance - Elder Kid got : " +marks);
		System.out.println("The Local - Younger Kid got : " +marks);
	}
	
	

	public static void main(String[] args) {
		Family2 F = new Family2();
		F.marksdata();

	}

}
