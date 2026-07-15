package PR1.week03.tutorial;

import java.util.Scanner;

public class PalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String userInput = sc.next();
		System.out.println("1. " + userInput + " is" + (isPalindrome(userInput) ? "" : " not") + " a palindrome!" );
		System.out.println("2. " + userInput + " is" + (isPalindrome2(userInput) ? "" : " not") + " a palindrome!" );
	}

	/*
	 *  1234 12345 || 1. reverse the string
	 */
	public static boolean isPalindrome(String str) {
		String reversedStr = "";
		for (int i = str.length()-1; i >= 0; i--) { // Complexity: length times
			reversedStr += str.charAt(i);
		}
		System.out.println("reversed: " + reversedStr);
		return str.equals(reversedStr);
	}

	/*
	 * 1234 12345 || 2. compare pairs
	 */
	public static boolean isPalindrome2(String str) {
		boolean isPalindrome = true;
		int left = 0;
		int right = str.length()-1;

		while (left < right) {
			if (str.charAt(left) != str.charAt(right)) {
				isPalindrome = false;
				break;
			}
			left++;
			right--;
		}
		return isPalindrome;
	}
}
