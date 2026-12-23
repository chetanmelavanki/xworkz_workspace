package com.xworkz.abstarctapp;

public class LightTester {
	public static void main(String[] args) {
		Switch on=new LightFactory().getLight("cflbulb");
		if(on !=null) {
			on.sOn();
			on.sOff();
		}
//		TubeLightImpl tube=new TubeLightImpl();
//		tube.sOn();
//		tube.sOff();
//		
//		CflBulbImpl cfl=new CflBulbImpl();
//		cfl.sOn();
//		cfl.sOff();
		
	}

}
