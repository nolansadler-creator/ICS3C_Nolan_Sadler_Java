package assignments;
import java.util.Scanner;

public class TimesTable {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);
		  
		  // Display welcome messages and prompt for input
		  System.out.println("Times table program.");
		  System.out.println("This program will show a times table for the number you input");
		  System.out.println("Enter a number");
		  
		  int maxNumber = sc.nextInt();
	        System.out.println();
	        //tes
	        
	        
	        
	        // Print the top header row (1 through maxNumber)
	        for (int col = 1; col <= maxNumber; col++)	{
	        	 System.out.print("\t" + col);
	        }
	        
	        System.out.println();
	        
	        // Print each row of the multiplication table
	        for (int row = 1; row <= maxNumber; row++) {
	            // Print the row header
	            System.out.print(row);
	            
	            // Print the products for the current row
	            for (int col = 1; col <= maxNumber; col++) {
	                System.out.print("\t" + (row * col));
	                
	                
	            }

	            System.out.println();
	            
	            sc.close();
	        }
	        }
	}


