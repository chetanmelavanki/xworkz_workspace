package com.xworkz.pgms;

public class ReverseString {
	public static void main(String[] args) {
		
		String rev="chetan";
		
		char a[]=rev.toCharArray();
		for(int i=rev.length()-1;i>=0;i--) {
			System.out.println(a[i]);
		}
	}
}
