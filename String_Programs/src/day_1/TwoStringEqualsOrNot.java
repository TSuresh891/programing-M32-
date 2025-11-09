package day_1;

import java.util.Scanner;

/**Q)Two String equals or not with out using equals()**/

public class TwoStringEqualsOrNot {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the String1");
		String s1=scan.next();
		System.out.println("enter the String2");
		String s2=scan.next();
		boolean flag=true;
		if(s1.length()==s2.length()) {
			for(int i=0;i<s1.length();i++) {
				if(s1.charAt(i)!=s2.charAt(i)) {
					flag=false;
					break;
				}
			}
		}
		else
			flag=false;
		if(flag==true)
			System.out.println("two strings are equals");
		else
			System.out.println("two Strings are not equals");
	}

}
