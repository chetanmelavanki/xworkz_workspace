package com;

import com.xworkz.classAndObject.Netherland;

public class testerNetherland 
{
	public static void main(String []args)
	{
		String lang=Netherland.Language;
		System.out.println(lang);
		
		Netherland res=new Netherland();
		
		String cap=res.capital;
		long pop=res.population;
		String dish=res.famousdish;
		
		System.out.println(cap+ "\n"+pop+ "\n "+dish);
		
		res.currency();
		res.pm();
		res.company();
		res.legends();
		res.famousDish();
		res.famousDress();
		res.famousDrink();
		res.famousFlower();
	}
		
		
	
}
