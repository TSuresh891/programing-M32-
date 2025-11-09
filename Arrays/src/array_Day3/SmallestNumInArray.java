package array_Day3;

import java.util.Scanner;
//Smallest Element in the array
public class SmallestNumInArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size");
		int size = sc.nextInt();

		int[] ar = new int[size];

		System.out.println("enter the array elements");
		for (int i = 0; i < ar.length; i++) {
			ar[i] = sc.nextInt();
		}
		int smallest=ar[0];
		for(int j=1;j<ar.length;j++) {
			if(ar[j]<smallest)
				smallest=ar[j];
		}
		System.out.println("The Smallest Element in the array is "+smallest);
	}
}
