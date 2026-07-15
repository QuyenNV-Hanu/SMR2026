package PR1.week02.tutorials;

import java.util.Scanner;

public class PrimeInvester {
	static void main(String[] args) {
		// Declare variables
		Scanner sc = new Scanner(System.in);
		int positiveInteger;
		boolean isPrime = true;

		// prompt user to input a positive integer
		System.out.println("Enter a positive integer: ");
		positiveInteger = sc.nextInt();

		// process
		if (positiveInteger <= 0) {
			System.out.println(positiveInteger + " is not a prime number!");
		}
		// Best solution: sqrt(positiveInteger); good solution: positiveInteger/2; acceptable solution: positiveInteger
		for (int i = 2; i <= positiveInteger/2; i++) {
			if (positiveInteger % i == 0) {
				isPrime = false;
				break;
			}
		}

		// print/return result
		System.out.println(positiveInteger + " is " + (isPrime ? "" : "not ") + "a prime number.");
	}
}
