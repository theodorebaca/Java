/*
Author: Theodore Baca
Email: Theodorebaca@gmail.com
Date: 4/6/16
Description:
Write a program that performs the following tasks:

Repeatedly prompts the user for a name which will be a String.  Store the name in an appropriate data structure to create a list of names.  Develop a way to exit the repeated prompt.
Ask the user the user for a name to search for in the data structure.  Return the position of where the name is in the list and print the position to the user.
The previous 2 tasks should occur in a menu that will let the user either add more names or search for names.
 */


import java.util.Scanner;
import java.util.ArrayList;

public class names {
	static Scanner in = new Scanner(System.in);
	static int repeat = 1;

	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<String>();
		menu(names);
	}

	public static void menu(ArrayList<String> names) {
		do {
			Scanner in = new Scanner(System.in);
			System.out.println("Enter 1 to add names, 2 to search for names, or 3 to exit program");
			int choice = in.nextInt();
			if (choice == 1) {
				inputNames(names);
			}
			if (choice == 2) {
				searchNames(names);
			}
			if (choice == 3) {
				System.exit(1);
			}
		} while (repeat == 1);
	}

	public static void searchNames(ArrayList<String> names) {

		while (true) {
			System.out.println("Enter a name to return it's position in the array. ~ to exit to menu");
			String searchName = in.next();
			char quit = searchName.charAt(0);
			if (quit == '~') {
				break;
			} else {
				for (int i = 0; i < names.size(); i++) {
					if (searchName.equals(names.get(i))) {
						System.out.println("Position: " + i);
					}
				}
			}
		}
	}

	public static void inputNames(ArrayList<String> names) {
		System.out.println("Enter names seperated by enter. ~ to exit to menu");
		while (true) {
			String newName = in.next();
			names.add(newName);
			char quit = newName.charAt(0);
			if (quit == '~') {
				break;
			}
		}
	}

}

		
