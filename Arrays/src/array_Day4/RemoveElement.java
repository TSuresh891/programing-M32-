package array_Day4;

import helper_class.*;
import java.util.Scanner;

public class RemoveElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] ar = ArrayOperations.readArray();
		System.out.println("Enter the index");
		int index = sc.nextInt();

		isRemove(ar, index);
	}

	public static void isRemove(int[] ar, int index) {
		int[] br = new int[ar.length - 1];

		if (index < 0 || index >= ar.length)
			System.out.println("Invalid index");
		else
			for (int i = 0; i < br.length; i++) {
				if (i < index)
					br[i] = ar[i];
				else
					br[i] = ar[i + 1];
			}
		ArrayOperations.display(br);

	}

}
