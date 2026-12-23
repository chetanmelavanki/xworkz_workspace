package com.xworkz.bikeapp;

public class Biketester {
	public static void main(String[] args) {
		//upcasting
		Bike b=new ktm();
		b.run();
		
		//downcasting
		
		ktm a=(ktm)b;
		a.run();
		a.speed(100);
		a.speed(100, 14);
		
		
		
	}


}
