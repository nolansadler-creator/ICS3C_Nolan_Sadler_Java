package assignments;

import java.util.Scanner;

public class Distance {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Enter distance 1: ");
		double seg1 = input.nextDouble();

		System.out.print("Enter distance 2: ");
		double seg2 = input.nextDouble();

		System.out.print("Enter distance 3: ");
		double seg3 = input.nextDouble();

		double total = seg1 + seg2 + seg3;

		System.out.printf("Total distance: %.2f%n", total);

		input.close();
	}

}