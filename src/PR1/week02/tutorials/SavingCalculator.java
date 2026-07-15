package PR1.week02.tutorials;

import java.util.Scanner;

public class SavingCalculator {
	static void main(String[] args) {
		// Declare variables
		Scanner sc = new Scanner(System.in);
		double balance;
		int noOfYear;
		double interestRate;

		// Prompt user to input
		System.out.println("How much money? ");
		balance = sc.nextDouble();
		System.out.println("How many years do you want to deposit your money?");
		noOfYear = sc.nextInt();
		System.out.println("What's the interest rate (%)?");
		interestRate = sc.nextDouble();

		// Process data
		for (int i = 1; i <= noOfYear; i++) {
			balance += balance * interestRate / 100;
		}

		// Print/Return the result
		System.out.printf("After %d years, you'll receive %.2f", noOfYear, balance);
	}
}
