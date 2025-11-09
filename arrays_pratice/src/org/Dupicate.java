package org;

import com.ArrayOperations;

public class Dupicate {
	public static void main(String[] args) {
		int[] arr=ArrayOperations.readArray();
		for(int i=0;i<arr.length;i++) {
			boolean flag=false;
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==arr[j] && i!=j) {
					arr[j]=Integer.MAX_VALUE;
					flag=true;
                    break;					
				}
			}
			if(arr[i]!=Integer.MAX_VALUE && flag==true) {
				System.out.println(arr[i]);
			}
			
		}
	}

}
