package PR1.week02.tutorials;

import java.util.Scanner;

public class PhoneBook {
	static void main(String[] args) {
		// Declare variables
		Scanner sc = new Scanner(System.in);
		String searchingName;
		String[] names = {"Micheal Myers", "Ash Williams", "William Shakers"};
		String[] phoneNumbers = {"333-8000" , "333-2323", "333-1234"};
		int foundPosition = -1;

		// prompt user
		System.out.println("Enter a name: ");
		searchingName = sc.nextLine();
		searchingName = searchingName.toLowerCase();

		// process data
		for (int i = 0; i < names.length; i++) {
			if (names[i].toLowerCase().indexOf(searchingName) >= 0) {
				foundPosition = i;
//				break;
			}
		}

		// print/return result
		if (foundPosition >= 0) {
			System.out.println("The phone number is: " + phoneNumbers[foundPosition]);
		}else{
			System.out.println("No result is found for \" "+searchingName+" \".");
		}
	}
}
