package assignments;

import java.util.Scanner;

public class RectanglePerimiter {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Enter the width of the rectangle: ");
		int width = input.nextInt();

		System.out.print("Enter the length of the rectangle: ");
		int length = input.nextInt();

		int perimeter = 2 * width + 2 * length;

		System.out.println("Perimeter: " + perimeter);

		input.close();
	}

}