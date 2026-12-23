package com.xworkz.excceptionapp;

public class Basic {
	public static void main(String[] args) {
		System.out.println("main methodd started");
	
		
		try {
		int a[]=new int[5];
		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;
		a[4]=5;
		a[5]=6;
		
		
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
				}
			}
		catch(Exception e) {
			e.printStackTrace();
			System.out.println("cannot add more elements");
		}
		try {	
			String st=null;
			String str="null";
			System.out.println(st.equals(str));
		}
		catch(Exception e){
			e.printStackTrace();
			System.out.println("u cannot access null pointer");
		}
		System.out.println("main method ended");
	}
	
}