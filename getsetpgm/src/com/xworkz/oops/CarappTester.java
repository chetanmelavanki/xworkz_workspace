package com.xworkz.oops;

import com.xworkz.oops.methodOverriding.Carapp;
import com.xworkz.oops.methodOverriding.SportCarapp;

public class CarappTester {
	public static void main(String[] args) {
		SportCarapp car=new SportCarapp();
		car.abs();
		car.door();
		car.drift();
		car.maxSpeed();
		car.turn("U");
		
		Carapp car1=new SportCarapp();
		car1.maxSpeed();
		
		Carapp spcar=new SportCarapp();
		spcar.maxSpeed();
	}

}
