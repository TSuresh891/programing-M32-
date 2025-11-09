package org;

public class Missing {
	public static void main(String[] args) {
		int[] arr= {4,6,8,9};
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]+1!=arr[i+1]){
				System.out.println(arr[i]+1 +" missing number");
			}
			
		}
	}

}
