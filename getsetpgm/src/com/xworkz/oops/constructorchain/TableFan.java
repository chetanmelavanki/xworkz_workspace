package com.xworkz.oops.constructorchain;

public class TableFan extends Fan {
	public byte noOfButtons;
	public String company;
	
	public TableFan() {
		
		super("Jahnson");
		System.out.println("Invoking child TableFan constructor");
	}
	
	public TableFan(byte noofbuttons,String brand)
	{
		super();
		noOfButtons=noofbuttons;
		company=brand;
		System.out.println("Invoking child 2 param table fan constructor");
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "table fan-[no of buttons="+noOfButtons+",company="+company+"]";
	}
	
}
