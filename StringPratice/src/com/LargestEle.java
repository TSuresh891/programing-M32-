package com;

import java.util.Scanner;

public class LargestEle {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String str=sc.nextLine();

		replace(str);
	}
	public static void replace(String s) {
		char[] ch=s.toCharArray();
		String larg="";
		String temp="";
		int j;
		for(j=0;ch[j]!=' ';j++) {
			larg=larg+ch[j];
		}
		for(int i=j+1;i<ch.length;i++) {
			temp="";
			for(int k=i;k<ch.length && ch[k]!=' ';k++) {
				temp=temp+ch[k];
				i++;
			}
			if(temp.length()>larg.length()) {
				larg=temp;
			}
		}
		System.out.println(larg);
	}

}
