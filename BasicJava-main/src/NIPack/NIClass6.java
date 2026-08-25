package NIPack;

public class NIClass6 {

	public static void main(String[] args) {
		int a = 63;
		int b = 91;
		int c = 52;
		
		if(a > c)   //1
		{
			System.out.println("Dog Barks"); //if1
				if(b > c)  //2
				{
					System.out.println("Tiger Runs");  //if2
					if(a > b)  //3
					{
						System.out.println("Fish Swims");  //if3
					}
					else  if(45 == 45)
					{
						System.out.println("Roses are Red");
					}
					System.out.println("Lion Roars");  //if2
				}
				System.out.println("Cat Says MEOW");  //if1
		}

	}

}
