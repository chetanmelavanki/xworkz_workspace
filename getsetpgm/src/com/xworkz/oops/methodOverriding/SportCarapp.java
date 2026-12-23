package com.xworkz.oops.methodOverriding;

public class SportCarapp extends Carapp {
	
	public void abs()
	{
		System.out.println("high level braeking system");
	}
	public void saftey() {
		System.out.println("you have airbags");
	}

	public void drift() {
		System.out.println("you can drift the car");
	}
	public String maxSpeed()
	{
		System.out.println("100kmph");
		return "100kmph";
	}
}
