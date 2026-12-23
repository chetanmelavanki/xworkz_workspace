package com.xworkz.excceptionapp;

import java.util.Scanner;

public class TwoCatch {
	public static void main(String[] args) {
		
		
		System.out.println("main methodd started");
	
		
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter a number");
			String name = sc.nextLine();
			long phoneNum=Long.parseLong(name);
			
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
		String st=null;
		String str="null";
		System.out.println(st.equals(str));
		
		Class.forName("com.xworkz.excceptionapp.TwoCatch");
		
	
		
		}
		
		catch(ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			System.out.println("cannot add more elements");
		}
		
		catch(NullPointerException a){
			a.printStackTrace();
			System.out.println("u cannot access null pointer");
		}
		catch (ClassNotFoundException f) {
			System.out.println("no class found from the given string");
			f.printStackTrace();
		}
		catch (NumberFormatException nf) {
			System.out.println("please enter a number in the text field");
			nf.printStackTrace();
		}
		System.out.println("main method ended");

	}

}
