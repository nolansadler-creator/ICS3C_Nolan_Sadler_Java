package assignments;
import java.util.Scanner;


public class WaveLength {

	public static void main(String[] args) {
		
		// Variables
		int WaveLength = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Height of Waves:");
		WaveLength = sc.nextInt();
		
		if (WaveLength >= 6) {
			System.out.println("Great day for surfing");
			
		} else if (WaveLength > 3) {
			System.out.println("Go body boarding!");
			
		} else if (WaveLength >= 0) {
			System.out.println("Go take a swim");
				
		} else {
			System.out.println(" What kind of surf is that?!");
		}

	}
			
		
		}

	
