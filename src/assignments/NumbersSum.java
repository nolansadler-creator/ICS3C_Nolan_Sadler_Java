package assignments;
import java.util.Scanner;

public class NumbersSum {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

        //Ask user for a number
        System.out.print("Enter a positive integer: ");
        int maxNumber = input.nextInt();

        int counter = 1;
        int sum = 0;

        // Loop from 1 through the entered number
        while (counter <= maxNumber) {
            System.out.println(counter);
            sum += counter; 
            counter++;      
        }

        // Display the total sum below the numbers
        System.out.println("Sum: " + sum);

        input.close();

	}

}