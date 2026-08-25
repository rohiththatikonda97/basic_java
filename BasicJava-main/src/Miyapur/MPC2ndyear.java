package Miyapur;

public class MPC2ndyear {
		
		void praveen()
		{
			System.out.println("Hai I am Praveen , I am still sleeping");
		}
		
		public static void main(String[] args)
		{
			System.out.println("Hai I am Main Method and I am the King");
			System.out.println("Hai I am JAFFA");
			MPC2ndyear V = new MPC2ndyear();
			V.praveen();  //here we are calling praveen method with Object reference V
			V.Sai();
			
			MPC2ndyear King123 = new MPC2ndyear();
			King123.Sai();
			
		}
		
		void Sai()
		{
			System.out.println("Hai I am Sai , I am Sleeping in the Class");
		}
		
}
