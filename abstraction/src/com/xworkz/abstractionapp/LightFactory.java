package com.xworkz.abstractionapp;
//Factory design factory
public class LightFactory {
	//use Switch Type instead of TubeLightImpl in below line 
	public static Switch getlight(String type) {
		if(type.equalsIgnoreCase("tubelight")) {
			return new TubeLightImpl();
			
		}
		else if(type.equalsIgnoreCase("cflbulb")) {
			return new CflBulbImpl();
		}
		else {
			System.out.println("invalid option");
		}
		return null;
	}
}