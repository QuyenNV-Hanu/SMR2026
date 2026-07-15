package PR1.week03.tutorial;

import java.util.Scanner;

public class DecToBin {
	public static void main(String[] args) {
		// Declare variables
		Scanner sc = new Scanner(System.in);
		int userInput;
		String binaryStr = "";

		do {
			// Prompt user to input
			System.out.println("Enter an integer: ");
			userInput = sc.nextInt();
		} while (userInput <= 0);

//		System.out.println(userInput);

		// Process data
		while (userInput != 0) {
			int remainder = userInput % 2;
			binaryStr = remainder + binaryStr;
			userInput /= 2;
		}

		// Print/Return result
		System.out.println(binaryStr);
	}
}
