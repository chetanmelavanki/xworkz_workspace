package com.xworkz.oops.constructorchain;

public class Fan {
	public byte noOfWings;
	public String branName;
	public String color;
	
	
	public Fan()
	{
		System.out.println("Invoking Fan default constructor");
	}
	public Fan(String bName)
	{
		System.out.println("Invoking parameterised constructor");
		branName=bName;
	}
	public Fan(byte noWings,String bName,String col)
	{
		this(bName);
		System.out.println("Invoking 3 parameterised constructor");
		noOfWings=noWings;
		color=col;
		
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return " noofwings= "+noOfWings  + "brand name=   "+branName+  "   coloue=    "+color;
	}
	

}
