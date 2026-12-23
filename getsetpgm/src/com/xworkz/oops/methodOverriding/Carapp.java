package com.xworkz.oops.methodOverriding;

public class Carapp {
	
	public String maxSpeed() {
		
		System.out.println("50kmph");
		return "50kmph";
	}
	
	public void start()
	{
		System.out.println("you can start the car");
	}
	public void stop()
	{
		System.out.println("you can stop the car");
		
	}
	public void  turn(String turn) {
		System.out.println("take "+ turn+"  turn");
	}
	public void door()
	{
		System.out.println("you can open door");
	}
}

