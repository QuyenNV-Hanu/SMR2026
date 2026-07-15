package PR1.week02.lecture.demo;

import java.util.Scanner;

public class Loops {
	private static int tempValue;

	static void main(String[] args) {
		// Arrays
		// Single-Dimensional Array
		double[] numbers = new double[10];
//		for (int i = 0; i < numbers.length; i++) {
//			System.out.print(numbers[i]+" - ");
//		}
		// Multi-dimensional array
		float[][] chessBoard = new float[8][8];
		chessBoard[2][4] = 999;
		chessBoard[3][6] = 888;
//		for (int row = 0; row < chessBoard.length; row++) {
//			for (int col = 0; col < chessBoard[row].length; col++) {
//				System.out.printf("%-10.3f",chessBoard[row][col]);
//			}
//			System.out.println();
//		}

		// For Loop with break, continue
		for (int i = 1; i <= 5; i++) {
//			System.out.print(i+ "-");
		}
//		System.out.println("\nBreak: ");
		for (int i = 1; i <= 15; i++) {
			if (i % 3 == 0) {
				break;
			}
//			System.out.print(i+ "-");
		}
//		System.out.println("\nContinue: ");
		for (int i = 1; i <= 15; i++) {
			if (i % 3 == 0) {
				continue;
			}
//			System.out.print(i+ "-");
		}

		// do..while, while
		int i = 0;
		while (i < 100) {
			if (i % 10 == 0) {
				i++;
				break;
			} else {
//				System.out.print(i+" - ");
				i++;
			}
		}

		Scanner sc = new Scanner(System.in);
		int[] numberArr = new int[20];
		int q = 0;
		int tempValue = 0;
		do {
//			System.out.println("Enter your number: ");
//			tempValue = sc.nextInt();
//			numberArr[q] = tempValue;
			q++;
		} while (tempValue != 0);

		for (int j = 0; j < numberArr.length; j++) {
//			System.out.print(numberArr[j] + " + ");
		}

		// pre-declare i,j,k
		int a;
		for (a = 0; a < 6; a++) {
			// do sth
		}
		System.out.println("A: "+a);

		for (int b = 0; b < 6; b++) {
			// do sth
		}
//		System.out.println("B: " + b); // Error: Not declared yet
	}
}
