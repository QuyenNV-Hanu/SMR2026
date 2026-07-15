package PR1.week02.tutorials;

import java.util.Scanner;

public class FactorialCalculator {
	static void main(String[] args) {
		// factorial of 5 = 5x4! = 5x4x3x2x1 = 1x2x3x4x5

		// declare variables
		Scanner sc = new Scanner(System.in);
		int input;
		int result = 1;

		// prompt user to input an integer
		System.out.println("Enter an integer: ");
		input = sc.nextInt();

		// process data
		// increasing: 1x2x3x4x5x...
		for (int i = 1; i <= input; i++) {
			result*=i;
		}
		System.out.println(result);

		result = 1;
		// decreasing: ...x5x4x3x2x1
		for (int i = input; i >= 1 ; i--) {
			result*=i;
		}
		System.out.println(result);
		// manual
//		result = 1;
//		result*=input;
//		input--;
//		result*=input;
	}
}
