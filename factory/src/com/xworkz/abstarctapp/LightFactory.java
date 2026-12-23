package com.xworkz.abstarctapp;

public class LightFactory {
		public Switch getLight(String type) {
			if(type.equalsIgnoreCase("tubelight")) {
				return new TubeLightImpl();
			}
			else if(type.equalsIgnoreCase("cflbulb")) {
				return new CflBulbImpl();
			}
			else {
				System.out.println("not availble");
			}
			return null;
			
		}
}
