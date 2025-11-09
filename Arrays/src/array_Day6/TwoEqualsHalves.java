package array_Day6;

import helper_class.*;
import java.util.Scanner;

public class TwoEqualsHalves {
	public static void main(String[] args) {
		// Scanner sc=new Scanner(System.in);
		int ar[] = ArrayOperations.readArray();

		twoEqualsHalves(ar);

	}

	public static void twoEqualsHalves(int ar[]) {
		if (ar.length % 2 == 0) {

			int br[] = new int[ar.length / 2];

			int cr[] = new int[ar.length / 2];

			for (int i = 0; i < ar.length; i++) {
				if (i < br.length)
					br[i] = ar[i];
				else
					cr[i - br.length] = ar[i];
			}
			ArrayOperations.display(br);
			ArrayOperations.display(cr);
		} else
			System.out.println("array size is not even");

	}
}
