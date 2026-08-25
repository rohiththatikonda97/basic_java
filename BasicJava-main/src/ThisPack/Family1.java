package ThisPack;

public class Family1 {
	
	int elderkidmarks = 95;   //instance variable
	
	void marksdata()
	{
		int youngerkidmarks = 39;  //local variable
		System.out.println("The Instance - Elder Kid got : " +elderkidmarks);
		System.out.println("The Local - Younger Kid got : " +youngerkidmarks);
	}

	public static void main(String[] args) {
		Family1 F = new Family1();
		F.marksdata();

	}

}
