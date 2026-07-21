package PR1.week06;

import java.util.Scanner;

public class CollectionProcessingMenu {
	private Scanner sc;

	public CollectionProcessingMenu(){
		this.sc = new Scanner(System.in);
	}

	// TODO: toString, getters, setters

	public void printMenu(){
		System.out.println("========= Menu =========");
		System.out.println("|| 1. Add items       ||");
		System.out.println("|| 2. Print items     ||");
		System.out.println("|| 3. Edit an item    ||");
		System.out.println("|| 4. Remove an item  ||");
		System.out.println("|| 5. Quit            ||");
		System.out.println("=======================");
		System.out.println("Choose an option: ");
	}

	public void startProgram(){
		int userIput;
		do {
			printMenu();
			userIput = sc.nextInt();
			sc.nextLine();
			switch (userIput) {
				case 1:
					System.out.println("Adding a new item...");
					break;
				case 2:
					System.out.println("Printing an item...");
					break;
				case 3:
					System.out.println("Editing an item...");
					break;
				case 4:
					System.out.println("Removing an item...");
					break;
				case 5:
					System.out.println("Quit!!!");
					break;
				default:
					System.out.println("Invalid choice! Please choose another option...");
			}
		}while (userIput != 5);
	}
}
