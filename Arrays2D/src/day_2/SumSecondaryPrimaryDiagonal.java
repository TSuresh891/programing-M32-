package day_2;

import helper_class.ArrayOperations;

public class SumSecondaryPrimaryDiagonal {
	public static void main(String[] args) {
		int[][] arr=ArrayOperations.readArray();
		
		int sumP=0;
		int sumS=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				
				if(i==j)
			        sumP=sumP+arr[i][j];
				if(i+j==arr.length-1)
					sumS=sumS+arr[i][j];
			}
			
		}
		System.out.println(sumP);
		System.out.println(sumS);
		System.out.println(sumS+sumP);
	}

}
