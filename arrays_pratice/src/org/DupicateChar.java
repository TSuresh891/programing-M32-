package org;

public class DupicateChar {
	public static void main(String[] args) {
		String s1="SJSNJFEFE";
		char[] ch=s1.toCharArray();
		char[] c=new char[ch.length];
		
		for(int i=0;i<ch.length;i++) {
			for(int j=0;j<ch.length;j++) {
				if(ch[i]==ch[j] && i!=j) {
					c[i]=ch[i];
					ch[j]=0;
				}
			}
		}
		for(int z=0;z<c.length;z++) {
			if(c[z]!=0) {
				System.out.println(c[z]);
			}
		}
	}

}
