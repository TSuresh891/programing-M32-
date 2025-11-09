package com;

import java.util.Scanner;

public class ArrayDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size");
		int size = sc.nextInt();
		int[] arr = new int[size];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		//System.out.println(arr[4]);
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0)
				arr[i] = arr[i];
			else {
				int temp = 0;
				if (i == size - 1)
					arr[i] = arr[i];
				else {
					temp = arr[i + 1];
					arr[i + 1] = arr[i];
					arr[i] = temp;

				}
			}

		}
		for (int j = 0; j < arr.length; j++) {

			System.out.print(arr[j]+" ");
		}

	}

}
