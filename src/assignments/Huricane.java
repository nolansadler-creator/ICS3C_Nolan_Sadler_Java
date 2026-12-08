package assignments;
import java.util.Scanner;

public class Huricane {

	public static void main(String[] args) {
		
		// Variables
		int Wind = 0;
		Scanner sc = new Scanner(System.in);
	
		// Prompt the user for the hurricane category
        System.out.print("Enter the hurricane category (1-5): ");
        int category = sc.nextInt();

        // Determine and display the wind speed using if/else if
        if (category == 1) {
            System.out.println("Category 1: 119 - 153 km/hr");
        } else if (category == 2) {
            System.out.println("Category 2: 154 - 177 km/hr");
        } else if (category == 3) {
            System.out.println("Category 3: 178 - 209 km/hr");
        } else if (category == 4) {
            System.out.println("Category 4: 210 - 249 km/hr");
        } else if (category == 5) {
            System.out.println("Category 5: greater than 249 km/hr");
        } else {
            System.out.println("Invalid category. Please enter a number between 1 and 5.");
        }

        sc.close();
		

	}

}
