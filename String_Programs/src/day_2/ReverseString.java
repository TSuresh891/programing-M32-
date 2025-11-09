package day_2;

import java.util.Scanner;

/**Q)WAJP to reverse a String**/
public class ReverseString {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the String");
		String s=scan.nextLine();
		char[] ch=s.toCharArray();
		int i=0;
		int j=ch.length-1;
		while(i<j) {
			char temp=ch[j];
			ch[j]=ch[i];
			ch[i]=temp;
			i++;
			j--;
		}
		System.out.println(ch);

	}
}
