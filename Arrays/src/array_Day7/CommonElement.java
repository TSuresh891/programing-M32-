package array_Day7;

import helper_class.*;

public class CommonElement {
	public static void main(String[] args) {

		int ar[] = ArrayOperations.readArray();

		int br[] = ArrayOperations.readArray();

		for (int i = 0; i < ar.length; i++) {
			boolean flag = false;
			for (int j = 0; j < br.length; j++) {
				if (ar[i] == br[j]) {
					br[j] = 0;
					flag = true;
				}
			}
			if (flag == true)
				System.out.println(ar[i]);
		}
	}
}
