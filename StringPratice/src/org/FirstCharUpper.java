package org;

import java.util.Scanner;

public class FirstCharUpper {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String s="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z')) {
				if(ch>='a' && ch<='z') {
					if((i==0 && ch!=' ')||str.charAt(i-1)==' ') {
						s=s+(char)(ch-32);
					}
					else
						s=s+ch;
				}
			}
			
			else {
				s=s+ch;
			}
		}
		System.out.println(s);

	}
}
