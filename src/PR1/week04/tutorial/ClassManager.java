package PR1.week04.tutorial;

import java.util.*;

public class ClassManager {
	private Map<String, List<String>> studentClass = new LinkedHashMap<>();
	private Scanner sc = new Scanner(System.in);

	public ClassManager(){

	}

	// TODO: getters & setters

	public void promptStudentInfo(){
		System.out.println("Enter class name: ");
		String className = sc.nextLine();
		System.out.println("Enter student name: ");
		String studentName = sc.nextLine();
		if (this.studentClass.containsKey(className)) {
			this.studentClass.get(className).add(studentName);
		}else{
			this.studentClass.put(className, new ArrayList<>());
			this.studentClass.get(className).add(studentName);
		}
	}

	public void printClassInfo(String className){
		if (this.studentClass.containsKey(className)) {
			List<String> students = this.studentClass.get(className);
			System.out.println(students.toString());
		}else {
			System.out.println("There is no such class!");
		}
	}

	public void startProgram(){
		int userIput;
		do {
			printMenu();
			System.out.println("Your choice: ");
			userIput = sc.nextInt();
			sc.nextLine();
			if (userIput == 1) {
				promptStudentInfo();
				System.out.println("Student info saved!");
			} else if ( userIput == 2) {
				System.out.println("Enter class name: ");
				String className = sc.nextLine();
				printClassInfo(className);
			} else {
				continue;
			}
		}while (userIput != 0);
	}

	public void printMenu(){
		System.out.println("======== Menu ========");
		System.out.println("|| 1. Add student    ||");
		System.out.println("|| 2. Display class  ||");
		System.out.println("|| 0. Exit           ||");
		System.out.println("=======================");
	}
}
