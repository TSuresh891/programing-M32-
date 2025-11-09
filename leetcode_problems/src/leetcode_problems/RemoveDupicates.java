package leetcode_problems;

import java.util.Arrays;

public class RemoveDupicates {
	public static void main(String[] args) {
		int[] arr= {1, 1, 1, 2, 2, 3, 3, 3};
		int i=0;
		int j=0;
		int z=arr.length-1;
		while(i<z) {
			if(arr[i]==arr[j] && j!=i) {
				while(j<z) {
					arr[j]=arr[j+1];
					j++;
				}
				z--;
				i++;
			}
			else {
				i++;
			}
	
		}
		System.out.println(Arrays.toString(arr));
	}

}
