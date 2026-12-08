package assignments;
import java.util.Scanner;

public class CircleCircumfrence {

	public static void main(String[] args) {

		double PI = 3.14;
		Scanner input = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        double radius = input.nextDouble();
  
        if (radius < 0) {
            System.out.println("Negative radii are illegal");
        } else {
            double circumference = 2 * PI * radius;
            System.out.println("Circumference: " + circumference);
        }
	}

}
