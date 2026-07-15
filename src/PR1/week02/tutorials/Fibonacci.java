package PR1.week02.tutorials;

import java.util.Scanner;

public class Fibonacci {
	static void main(String[] args) {
		// Fibonacci series: 0 1 1 2 3 5 8 13 21 34 55 89

		Scanner sc = new Scanner(System.in);
		int currentNumber;
		int firstNumber = 0;
		int secondNumber = 1;
		String result = "Fibonacci: ";
		System.out.println("Enter a positive integer: ");
		int number = sc.nextInt();


		if (number <= 0) {
			System.out.println("Invalid input!");
		} else if (number == 1) {
			result += firstNumber + " ";
		} else if (number == 2) {
			result += firstNumber + " " + secondNumber;
		} else {
			result += firstNumber + " " + secondNumber + " ";
			for (int i = 3; i <= number; i++) {
				currentNumber = firstNumber + secondNumber;
				result += currentNumber + " ";
				firstNumber = secondNumber;
				secondNumber = currentNumber;
			}
		}
		System.out.println(result);
	}
}
