package org;

import java.util.Scanner;

public class ArraysMergeAndSort {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr1= {9,8,73,29,30,2};
		int[] arr2= {73,405 ,83,93,2,45};
		int[] arr=new int[arr1.length+arr2.length];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;i<arr1.length;j++) {
				arr[i]=arr1[i];
				i++;
			}
			for(int z=0;z<arr2.length;z++) {
				arr[i]=arr2[z];
				i++;
			}
		}
		
		for(int x=0;x<arr.length-1;x++) {
			int temp=0;
			for(int y=x+1;y<arr.length;y++) {
				if(arr[x]>arr[y]) {
					temp=arr[x];
					arr[x]=arr[y];
					arr[y]=temp;
				}
			}
			
		}
		for(int k=0;k<arr.length;k++) {
			System.out.print(arr[k]+" ");
		}

	}

}
