package sandbox;
import java.util.Scanner;

public class InputOutput {

	public static void main(String[] args) {
	
		// Variables
		Scanner scan = new Scanner(System.in);
		String userName = "";
		int myInteger = 0;
		double myDouble = 0.0;
		
		//input/output
//		System.out.println ("Enter your name");
//		userName = scan.nextLine();
		
//		System.out.println("NAME: " + userName);
		
		
//		System.out.println("Enter an integer");
//		myInteger = scan.nextInt();
		
		System.out.println("Enter decimal");
		myDouble = scan.nextDouble();
		System.out.println("Decimal: " + myDouble);
		
	}

}
