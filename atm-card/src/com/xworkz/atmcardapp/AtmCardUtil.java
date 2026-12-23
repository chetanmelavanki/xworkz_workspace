package com.xworkz.atmcardapp;

import com.xworkz.atmcardapp.dto.AtmCardDTO;

public class AtmCardUtil {
	public static void main(String[] args) {
		
		AtmCardDTO atm=new AtmCardDTO();
		int a=10;
		atm.setAtmCardNo(122652651);
		atm.setAtmName("rupay");
		atm.setCvNo(867);
		
		
		
		AtmCardDTO atm1=new AtmCardDTO();
		
		atm1.setAtmCardNo(122652651);
		atm1.setAtmName("classic");
		atm1.setCvNo(590);
		
		System.out.println(atm);
		System.out.println(atm1);
		
		System.out.println(atm1.hashCode());
		
		System.out.println(atm1.equals(atm));
		
	}

}
