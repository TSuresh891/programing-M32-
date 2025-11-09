package day_2;

import helper_class.ArrayOperations;

public class EvenOddCount {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		int ec=0;
		int oc=0;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				if(arr[i][j]%2==0)
					ec++;
				else
					oc++;
			}
		}
		System.out.println("count of even number "+ec);
		System.out.println("count of odd number "+oc);
		
	}

}
