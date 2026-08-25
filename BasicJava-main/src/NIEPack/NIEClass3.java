package NIEPack;

public class NIEClass3 {

	public static void main(String[] args) {
		int marks = 90;
		
		if(marks >= 35 && marks < 50)
		{
			System.out.println("The Student just passed");
		}
		else if(marks >= 50 && marks < 60)
			{
				System.out.println("The  Student got Second Class");
			}
			else if(marks>= 60 && marks < 90)
				{
					System.out.println("The Student got First Class");
				}
				else if(marks >= 90)
					{
						System.out.println("The Student got Distinction");
					}
					else
						{
							System.out.println("The Student Got Failed");
						}
	}

}
