package array_Day3;

import java.util.Scanner;

// Factorial of each number in array
public class FactorialOfEachElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size");
		int size = sc.nextInt();

		int[] ar = new int[size];

		System.out.println("enter the array elements");
		for (int i = 0; i < ar.length; i++) {
			ar[i] = sc.nextInt();
		}
		for (int j = 0; j < ar.length; j++) {
			int result = isFactorial(ar[j]);
			System.out.println(ar[j]+"------->"+result);
		}

	}

	public static int isFactorial(int n) {
		int fac = 1;
		for (int i = 1; i <= n; i++) {
			fac = fac * i;
		}
		return fac;
	}
}
