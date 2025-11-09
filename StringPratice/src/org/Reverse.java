package org;

public class Reverse {
	public static void main(String[] args) {
		String str="i am suresh";
		StringBuilder sb=new StringBuilder();
//		char[]  ch=str.toCharArray();
		for(int i=str.length()-1;i>=0;i--) {
			int last=i;
			while(i>=0 && str.charAt(i)!=' ' ) {
				i--;
			}
			int first=i+1;
			while(first<=last) {
				sb=sb.append(str.charAt(first++));
			}
			if(i>0) {
				sb=sb.append(' ');
			}
		}
		System.out.println(sb);
	}

}
