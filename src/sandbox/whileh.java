package sandbox;
import java.util.Scanner;

public class whileh {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		boolean validEntry = false; 
		int userInput =0;
		
		while (validEntry == false) {
			try {
				System.out.println("Enter integer bigger than 0 \n");
				userInput = Integer.parseInt(sc.next());
				if (userInput<=0) {
					throw new Exception();
					
				}
				validEntry = true;
			}

			catch(Exception e) {
				System.out.print("Try again \n");
				validEntry = false;

			}
		}
		
		
	}

}
