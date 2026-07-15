package PR1.week03.tutorial;

import java.util.Scanner;

public class StringProcessing {
	static final String VOWEL_STRING = "UEOAIueoai";

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String userInput = sc.nextLine();
		// a. Print only the uppercase letters in the string.
		printUppercase(userInput);
		// b. Every second letter of the string, ignoring other characters such as spaces and symbols.
		// For example, if the string is "abc, defg", then the program should print out aceg.
		printEvenLetters(userInput);
		// c. Print the string, with all vowels replaced by an underscore (_).
		printStringIgnoreVowel(userInput);
		// d. Print the number of vowels in the string.
		System.out.println("\nNumber of vowel: " + countVowel(userInput));
		// e. Print the positions of all vowels in the string.
		printVowelPosition(userInput);
	}

	public static void printUppercase(String str) {
		for (int i = 0; i < str.length(); i++) {
			char currentChar = str.charAt(i);
			if (Character.isUpperCase(currentChar)) {
				System.out.print(currentChar);
			}
		}
		System.out.println();
	}

	public static void printEvenLetters(String str) {
		int count = -1;
		for (int i = 0; i < str.length(); i++) {
			char currentChar = str.charAt(i);
			if (Character.isLetter(currentChar)) {
				count++;
				if (count % 2 == 0) {
					System.out.print(currentChar);
				}
			}
		}
		System.out.println();
	}

	public static void printStringIgnoreVowel(String str) {
		for (int i = 0; i < str.length(); i++) {
			char currentChar = str.charAt(i);
			if (VOWEL_STRING.contains(currentChar+"")){
				System.out.print("_");
			}else{
				System.out.print(currentChar);
			}
		}
	}

	public static int countVowel(String str) {
		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			char currentChar = str.charAt(i);
			if (VOWEL_STRING.contains(currentChar+"")){
				count++;
			}
		}
		return count;
	}

	public static void printVowelPosition(String str) {
		for (int i = 0; i < str.length(); i++) {
			char currentChar = str.charAt(i);
			if (VOWEL_STRING.contains(currentChar+"")){
				System.out.print(i+" ");
			}
		}
	}
}
