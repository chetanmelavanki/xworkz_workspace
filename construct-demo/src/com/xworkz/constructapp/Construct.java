package com.xworkz.constructapp;

public class Construct {
	public static void main(String[] args) {
		Construct con=new Construct();
		Construct con1=new Construct("pradeep");
		Construct con2=new Construct("Pitti",22,55.4f);
		
		
	}
	String name;
	int age;
	float wight;
	
	 Construct() {
		 System.out.println("Invoking default constructor");
		 
	}
	 Construct(String n){
		 this();
		 System.out.println("invoking single parameterized consructor");
	 }
	
	 Construct(String n,int a,float w){
		this(n);
		 name=n;
		 age=a;
		 wight=w;
		 System.out.println("name= "+n+"age="+a+"weight="+w);
		 
		 
	 }
	  
}
