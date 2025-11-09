package array_Day1;

import java.util.Scanner;
// Taking user input and printing array
public class Program_1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("Enter the data into array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Printing array");
		for(int j=0;j<arr.length;j++) {
			System.out.println(arr[j]);
		}
	}

}
