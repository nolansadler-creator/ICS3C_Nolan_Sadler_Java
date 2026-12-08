package assignments;
import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a positive integer");
		int num = sc.nextInt();
		
		long factorial = 1;
		
		if (num < 0)	{
			System.out.println("Factorial doesn't exist for negative numbers, Enter a positive one");
			
		  } else {
			  //Multiply Numbers from 1 to num using loop
			  for (int i = 1; i <= num; i++)	{

				  factorial *=i;
			  }
			  
			  System.out.println("The Factorial of " + num + " is " + factorial);
			  
			  sc.close();
		}

	}

}
