package PR1.week01.tutorials;

import java.util.Scanner;

public class StudentInfo {
	public static void main(String[] args) {
		// Declare variables
		String inputStr;
		Scanner sc = new Scanner(System.in);

		// Prompt user to input sth
		System.out.println("Enter two characters: ");
		inputStr = sc.nextLine();

		// Process data
		if (inputStr.length() == 2) {
			//Print/Return the result
			char major = inputStr.charAt(0);
			char status = inputStr.charAt(1);
			String result = "";
			// Check the major
			if (major == 'm' || major == 'M'){
				result = "Mathematics";
			} else if (major == 'i' || major == 'I') {
				result = "Information Technology";
			} else if (major == 'c' || major == 'C') {
				result = "Computer Science";
			}else{
				result = "Invalid input";
			}
			// chech the status
			if (result != "Invalid input") {
				if (status == '1') {
					result += " Freshman";
				} else if (status == '2') {
					result += " Sophomore";
				}else if (status == '3') {
					result += " Junior";
				} else if (status == '4') {
					result += " Senior";
				}else {
					result = "Invalid input";
				}
			}
			// print result
			System.out.println(result);
		}else {
			System.out.println("Invalid input");
		}

		//Print/Return the result
	}
}
