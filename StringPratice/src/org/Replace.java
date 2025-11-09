package org;

public class Replace {
	public static void main(String[] args) {
		String str=" I am Suresh ";
		System.out.println(str);
		str=str.trim();
		System.out.println(str);
		str=str.replaceAll(" ","");
		System.out.println(str);
		
	}

}
