package helper_class;

import java.util.Scanner;

public class ArrayOperations {
	public static int[][] readArray() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size rows");
		int rows = sc.nextInt();

		System.out.println("Enter the size columns");
		int columns = sc.nextInt();
		int arr[][] = new int[rows][columns];

		System.out.println("enter the elements in array");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}

		}
		return arr;
	}

	public static void display(int[][] arr) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

	}

}
