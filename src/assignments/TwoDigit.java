package assignments;

import java.util.Scanner;

public class TwoDigit {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Enter a two-digit number: ");
		int number = input.nextInt();

		int tensDigit = number / 10;
		int onesDigit = number % 10;
		int sum = tensDigit + onesDigit;

		System.out.println("Sum of the digits: " + sum);

		input.close();
	}

}
