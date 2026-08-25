package SwitchPack;

public class Switch5 {

	public static void main(String[] args) {
		String m = "May";
		
		switch(m)
		{
		case "Oct": System.out.println("Month is October");
				//break;
		case "Jun": System.out.println("Month is June");
				//break;
		case "Jan": System.out.println("Month is January");
				//break;
		case "Nov": System.out.println("Month is November");
				//break;
		case "Apr": System.out.println("Month is April");
				break;  
		case "Feb": System.out.println("Month is Febuary");
				break;
		case "My": System.out.println("Month is May");
				break;
		case "Sep": System.out.println("Month is September");
				break;
		case "Aug": System.out.println("Month is August");
				break;
		case "Mar": System.out.println("Month is March");
				break;
		case "Dec": System.out.println("Month is December");
				break;
		case "Jul": System.out.println("Month is July");
				break;
		default : System.out.println("Entered Month code is Incorrect");
				break;
		}

	}

}
