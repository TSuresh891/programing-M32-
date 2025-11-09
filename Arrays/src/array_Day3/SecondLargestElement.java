package array_Day3;

import java.util.Scanner;

//Second Largest Element of array
public class SecondLargestElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size");
		int size = sc.nextInt();

		int[] ar = new int[size];

		System.out.println("enter the array elements");
		for (int i = 0; i < ar.length; i++) {
			ar[i] = sc.nextInt();
		}
		int flargest = ar[0];
		int slargest = ar[1];

		for (int j = 0; j < ar.length; j++) {
			if (ar[j] > flargest) {
				slargest = flargest;
				flargest = ar[j];
			} else if (ar[j] > slargest && ar[j] != flargest)
				slargest = ar[j];

		}
		System.out.println("Second largest element is " + slargest);

	}

}
