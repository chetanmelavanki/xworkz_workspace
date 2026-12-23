package com.xworkz.pgms;

public class NumOfChar {
	public static void main(String[] args) {
		String s="hi";
		int count=0;
		char ch[]=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			count++;
		}
		System.out.println(count);
		
	}
}
