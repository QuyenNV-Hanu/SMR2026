package PR1.week04.tutorial;

import java.util.Scanner;

public class PasswordVerifierTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a new password:");
		String userInput = sc.nextLine();
		PasswordVerifier pv = new PasswordVerifier(userInput);
		int point = pv.evaluatePassword();
		System.out.print("\nStrength: " + point);
		if (point < 3) {
			System.out.println(" (weak)");
		} else if (point >= 3 && point <= 4) {
			System.out.println(" (medium)");
		}else{
			System.out.println(" (strong)");
		}
	}
}
