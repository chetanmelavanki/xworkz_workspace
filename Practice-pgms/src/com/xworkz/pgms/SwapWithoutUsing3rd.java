package com.xworkz.pgms;

public class SwapWithoutUsing3rd {
	public static void main(String[] args) {
		String a="chetan";
		String b="melavanki";
		
		a=a+b;
		b=a.substring(0,a.length()-b.length());
		a=a.substring(b.length());
		System.out.println(a+" "+b);
	}
}
