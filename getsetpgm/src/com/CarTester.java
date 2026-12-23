package com;

import com.xworkz.oops.encapsulation.CarDTO;

public class CarTester {
	public static void main(String []args)
	{
		CarDTO car=new CarDTO();
		
		car.setCarBrand("toyota");
		System.out.println(car.getCarBrand());
		
		car.setCarName("fortuner");
		System.out.println(car.getCarName());
		
	}

}
