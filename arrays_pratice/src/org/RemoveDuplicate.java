package org;

import java.util.Arrays;

public class RemoveDuplicate {
	public static void main(String[] args) {
		int[] arr= {10, 10, 20, 20, 20, 30, 40, 40};
		int i=0;
		int z=arr.length-1;
		while(i<z) {
			if(arr[i]==arr[i+1]) {
				for(int j=i+1;j<=z;j++) {
					arr[j-1]=arr[j];
				}
				z--;
			}
			else
				i++;
		}
        int[] results=Arrays.copyOf(arr, z+1);
		System.out.println(Arrays.toString(results));
	}

}
