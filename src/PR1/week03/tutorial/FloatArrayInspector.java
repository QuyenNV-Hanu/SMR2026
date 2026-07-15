package PR1.week03.tutorial;

import java.util.Scanner;

public class FloatArrayInspector {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double[] floatArr;
		int floatArrLength;

		System.out.println("How many numbers do you want to process?");
		floatArrLength = sc.nextInt();
		floatArr = new double[floatArrLength];

		for (int i = 0; i < floatArr.length; i++) {
			System.out.println("Enter element " +(i+1)+": ");
			floatArr[i] = sc.nextDouble();
		}
//		for (int i = 0; i < floatArr.length; i++) {
//			System.out.print(floatArr[i] + " - ");
//		}

		System.out.println("Average: " + calAverage(floatArr));
		System.out.println("Min: " + getSmallestFloat(floatArr));
		System.out.println("Max: " + getLargestFloat(floatArr));
		System.out.println("Range: " + getRange(floatArr));
	}

	public static double calAverage(double[] arr) {
		double average;
		double sum = arr[0];
		for (int i = 1; i < arr.length; i++) {
			sum += arr[i];
		}
		average = sum / arr.length;
		return average;
	}

	public static double getSmallestFloat(double[] arr) {
		double min = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (min >= arr[i]) {
				min = arr[i];
			}
		}
		return min;
	}

	public static double getLargestFloat(double[] arr) {
		double max = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (max <= arr[i]) {
				max = arr[i];
			}
		}
		return max;
	}
	 public static double getRange(double[] arr) {
		double min = getSmallestFloat(arr);
		double max = getLargestFloat(arr);
		return max - min;
	 }
}
