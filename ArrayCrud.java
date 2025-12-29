
package employeeApp;

import java.util.Scanner;

public class ArrayCrud {
	static int currentSize = 0;
	static int ar[];

	static void insert(Scanner sc) {
		if (ar.length == currentSize) {
			System.out.println("array is overflow");
			return;
		}
		System.out.println("Enter element to insert:");
		int ele = sc.nextInt();
		ar[currentSize] = ele;
		currentSize++;
		System.out.println(ele + "is successfully Inserted");

	}

	static void search(Scanner sc) {
		System.out.println("Enter Element To Search:");
		int ele = sc.nextInt();
		boolean found = false;

		for (int i = 0; i < ar.length; i++) {
			if (ele == ar[i]) {
				System.out.println("ELement found at position:" + i);
				found = true;
				break;

			}
		}
		if (!found) {

			System.out.println("Element is Not found");
		}
	}

	static void delete(Scanner sc) {
		System.out.println("Enter positin to delete");
		int position = sc.nextInt();
		if (position >= 0 && position < currentSize) {
			for (int i = position; i < currentSize - 1; i++) {
				ar[i] = ar[i + 1];
			}
			ar[currentSize - 1] = 0;
			currentSize--;
			System.out.println("Element is Deleted Successfully");
		} else {
			System.out.println("Invalid position");
		}
	}

	static void displayAll() {
		System.out.println("Full Array:");
		for (int i = 0; i < ar.length; i++) {
			System.out.print(ar[i] + " ");
		}
		System.out.println();
	}

	static void display() {
		if (currentSize == 0) {
			System.out.println("No Elements Yet");
			return;
		}
		System.out.println("Inserted Elements:");
		for (int i = 0; i < currentSize; i++) {
			System.out.println(ar[i] + " ");
		}
		System.out.println();
	}

	static void update(Scanner sc) {
		System.out.println("Enter Position to Update");
		int position = sc.nextInt();
		if (position >= 0 && position < ar.length) {
			System.out.println("Enter value to update:");
			int value = sc.nextInt();
			ar[position] = value;
			System.out.println("Arrays is Updated");
		} else {
			System.out.println("Invalid Position");
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Sixe of array:");
		int size = sc.nextInt();
		ar = new int[size];
		currentSize = 0;

		boolean exit = false;
		while (!exit) {
			System.out.println("Enter the option");
			System.out.println("1.Insert the element");
			System.out.println("2.search the element");
			System.out.println("3.Delete the element");
			System.out.println("4.Display Total Array");
			System.out.println("5.Display Inserted elements");
			System.out.println("6.Update the Element");
			System.out.println("7.Exit");
			int op = sc.nextInt();
			switch (op) {
			case 1:
				insert(sc);
				break;
			case 2:
				search(sc);
				break;
			case 3:
				delete(sc);
				break;
			case 4:
				displayAll();
				break;
			case 5:
				display();
				break;
			case 6:
				update(sc);
				break;
			case 7:
				exit = true;
				break;

			}
		}

	}

}
