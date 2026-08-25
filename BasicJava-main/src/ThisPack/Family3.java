package ThisPack;

public class Family3 {
	int marks = 95;   //instance variable
	
	void marksdata()
	{
		int marks = 39;  //local variable
		System.out.println("The Instance - Elder Kid got : " +this.marks);
		System.out.println("The Local - Younger Kid got : " +marks);
	}
	

	public static void main(String[] args) {
		Family3 F = new Family3();
		F.marksdata();

	}

}
