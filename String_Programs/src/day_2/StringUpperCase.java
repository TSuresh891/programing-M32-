package day_2;

import java.util.Scanner;

/**Q)WAJP to convert given string into upper case with out using inbuild
 * methods **/

public class StringUpperCase {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the String");
		String s=scan.nextLine();
		char[] ch=s.toCharArray();
		for(int i=0;i<s.length();i++) {
			if(ch[i]>='a' && ch[i]<='z') {
				 ch[i]=(char)(ch[i]-32);
			}
		}
		String str=new String(ch);
		System.out.println(str);
	}
}
