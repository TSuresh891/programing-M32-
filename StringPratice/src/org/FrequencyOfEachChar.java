package org;

//import java.util.Scanner;
//
//public class FrequencyOfEachChar {
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("enter the string");
//		String s=sc.nextLine();
//		int[] ch=new int[26];
//		for(int i=0;i<s.length();i++) {
//			char c=s.charAt(i);
//			ch[c-65]++;
//		}
//		for(int j=0;j<ch.length;j++) {
//			if(ch[j]!=0) {
//				System.out.println((char)(j+65)+" -----> "+ch[j] );
//			}
//		}
//	}
//
//}

public class FrequencyOfEachChar {
	public static void main(String[] args) {
		String str="ABBCCAaaabbbcd";
		isFrequency(str);
	}
	public static void isFrequency(String str)
	{
		int [] count=new int[128];
		for(int i=0;i<str.length();i++)
		{
			char ch = str.charAt(i);
			count[ch]++;				//count is an integer array , ch is an one character it converts ascii and increments the value inside that
										//for example count[A] as count is integer array it becomes count[65] it increments value in count[65].
		}
		for(int i=0;i<count.length;i++)
		{
			if(count[i]!=0)
			{
				System.out.println((char)i + "--->" + count[i]);
			}
		}
	}
}
