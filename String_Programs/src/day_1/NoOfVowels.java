package day_1;

import java.util.Scanner;

/**Q)WAJP to find number of vowels**/
public class NoOfVowels {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the String");
		String s1=scan.nextLine();
		int count=0;
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||
				ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
				count++;		
		}
		  System.out.printf("the count of vowels is "+count);
	}

}
