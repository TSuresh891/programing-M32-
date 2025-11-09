package array_Day9;

import helper_class.*;

public class MissingElement {
	public static void main(String[] args) {
		int ar[] = ArrayOperations.readArray();
		int missing = 0;
		for (int i = 0; i < ar.length; i++) {
			for (int j = i + 1; j < ar.length; j++) {
				if (ar[i]+1 != ar[j]) {
					missing = ar[i] + 1;
				}
			}

		}
		System.out.println(missing);
	}

}
