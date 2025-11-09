package string_day6;

import java.util.Scanner;

public class ReverseWordWithMeaning {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		isReverse(str);
	}
	public static void isReverse(String str) {
		/**
//		String s1="";{instead of string use (StringBuffer or StringBuilder)
		 beacuse it is efficient and it will avoid creating objects
		 unnessaryly}
		**/
		StringBuilder sb=new StringBuilder();
		char[] ch=str.toCharArray();
		for(int i=ch.length-1;i>=0;i--) {
			int l=i;
			while(i>=0 && ch[i]!=' ') {
				i--;
			}
			int f=i+1;
			while(f<=l) {
				sb=sb.append(ch[f]);
				f++;
			}
			if(i>=0) {
				sb=sb.append(' ');
			}
		}
		System.out.println(sb);
	}
}


       //logic-2
//String[] str = s.split(" ");
//int j=0;
//for(int i=str.length-1;j<i;i--) {
//	String temp=str[i];
//	str[i]=str[j];
//	str[j++]=temp;
//}
//System.out.println(Arrays.toString(str));
//System.out.println(String.join(" ", str));


