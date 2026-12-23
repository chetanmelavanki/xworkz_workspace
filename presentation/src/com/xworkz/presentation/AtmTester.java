package com.xworkz.presentation;

import com.xworkz.presentation.dto.AtmDTO;

public class AtmTester {
	public static void main(String[] args) {
		AtmDTO atm=new AtmDTO();
		
		atm.hashCode();
		atm.setAtmName("sbi");
		atm.setAtmNo(21283687);
		atm.setCvNo(562);
		
		AtmDTO atm1=new AtmDTO();
		atm1.setAtmName("hdfc");
		atm1.setCvNo(342);
		atm1.setAtmNo(32433433);
		
		
		atm.equals(atm1);
	}

}
