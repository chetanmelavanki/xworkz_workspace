package com.xworkz.abstractionapp;

public class LightTester {
	public static void main(String[] args) {
//		Switch switch1=LightFactory.getlight("Tubelight");
//		if(switch1 !=null) {
//			switch1.sOn();
//			switch1.sOff();
//		}
//		Switch switch2=LightFactory.getlight("cflbulb");
//		if(switch2 !=null) {
//			switch2.sOn();
//			switch2.sOff();
//		}
		//abstraction
		Switch switch2=new TubeLightImpl();
		switch2.sOff();
		switch2.sOn();
		
		Switch switch3=new CflBulbImpl();
		switch3.sOff();
		switch3.sOn();
	}

}
