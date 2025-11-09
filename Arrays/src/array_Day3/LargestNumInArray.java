package array_Day3;

import java.util.Scanner;
// Largest Element in the array
public class LargestNumInArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size");
		int size = sc.nextInt();

		int[] ar = new int[size];

		System.out.println("enter the array elements");
		for (int i = 0; i < ar.length; i++) {
			ar[i] = sc.nextInt();
		}
		int largest=ar[0];
		for(int j=0;j<ar.length;j++) {
			if(ar[j]>largest)
				largest=ar[j];
		}
		System.out.println("Largest element in array is "+largest);
	}

}
