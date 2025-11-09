package org;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseWordPosition {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the String");
		String s = sc.nextLine();

		//		//loqic-1
		//		String[] str = s.split(" ");
		//		int j=0;
		//		for(int i=str.length-1;j<i;i--) {
		//			String temp=str[i];
		//			str[i]=str[j];
		//			str[j++]=temp;
		//		}
		////		System.out.println(Arrays.toString(str));
		//		System.out.println(String.join(" ", str));


		//logic-2
		StringBuilder sb=new StringBuilder();
		char[] ch = s.toCharArray();
		for(int i=ch.length-1;i>=0;i--) {
			int l=i;
			while(i>=0 && ch[i]!=' ') {
				i--;
			}
			int f=i+1;
			while(f<=l) {
				sb=sb.append(ch[f++]);
			}
			if(i>=0) {
				sb=sb.append(' ');
			}
		}
		System.out.println(sb);
	}

}
