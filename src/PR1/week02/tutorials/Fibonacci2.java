package PR1.week02.tutorials;

import java.util.Scanner;

public class Fibonacci2 {
	static void main(String[] args) {
		// Declare variables
		Scanner sc = new Scanner(System.in);
		int currentNumber;
		int[] fibonacciNumbers;

		// Prompt user
		System.out.println("Enter a positive number: ");
		int posNumber = sc.nextInt();

		if (posNumber <= 0) {
			System.out.println("There is no fibonacci number!");
		}else if (posNumber == 1) {
			System.out.println("Fabonacci: 0");
		}else{
			fibonacciNumbers = new int[posNumber+1];
			fibonacciNumbers[1] = 0;
			fibonacciNumbers[2] = 1;
			for (int i = 3; i <= posNumber; i++) {
				fibonacciNumbers[i] = fibonacciNumbers[i-1] + fibonacciNumbers[i-2];
			}
			System.out.print("Fibonacci: ");
			for (int i = 1; i <= posNumber; i++) {
				System.out.print(fibonacciNumbers[i] + " ");
			}
		}
	}
}
