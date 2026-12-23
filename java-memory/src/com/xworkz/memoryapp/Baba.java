package com.xworkz.memoryapp;

public class Baba {
	public static void main(String[] args) {
		Baba baba=new Baba();
		System.out.println(baba);
		
		baba=null;
		System.out.println(baba);
		System.gc();
		
	}
	
}
