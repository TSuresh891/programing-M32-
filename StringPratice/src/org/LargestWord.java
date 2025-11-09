package org;

import java.util.Scanner;

public class LargestWord {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the string");
	String s=sc.nextLine();
//	String word="";
//	String largest="";
//	char[] arr=s.toCharArray();
//	for(int i=0;i<arr.length-1;i++) {
//		if(i==0 && arr[i]!=' ') {
//			word=word+arr[i];
//		}
//		if(arr[i]==' ' && arr[i+1]!=' ') {
//			word="";
//			for(int j=i+1 ;j<arr.length && arr[j]!=' ';j++) {
//				word=word+arr[j];
//			}
//			if(word.length()>largest.length()) {
//				largest=word;
//				i++;
//				}
//		}
//	}
//	 System.out.println("largest word :"+largest);
	
	
	String[] str=s.split(" ");
	String largest=str[1];
	for(int i=1;i<str.length;i++) {
		if(str[i].length()>largest.length()) {
			largest=str[i];
		}
	}
	System.out.println(largest);
  }
}
