package PR1.week02.tutorials;

import java.util.Scanner;

public class BMICalculator {
	public static void main(String[] args) {
		// Declare variables
		double weight;
		double height;
		double bmi;
		Scanner sc = new Scanner(System.in);

		// Prompt user to input sth
		System.out.println("Enter your weight: ");
		weight = sc.nextDouble();
		System.out.println("Enter your height: ");
		height = sc.nextDouble();

		// Process the data
		bmi = weight / Math.pow(height, 2);

		// Print/Return the result
		System.out.printf("Your BMI: %.2f (kg/m2)", bmi);
	}
}
