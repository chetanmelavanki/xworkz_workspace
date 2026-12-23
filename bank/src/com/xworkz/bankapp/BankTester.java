package com.xworkz.bankapp;

public class BankTester {
	public static void main(String[] args) {
	
		Atm bnakImpl=new SbiBnakImpl();
		bnakImpl.swipe();
		
		Atm atmImpl=new UnionBankAtmImpl();
		atmImpl.swipe();
		
		Atm bankImpl1=new HdfcBankImpl();
		bankImpl1.swipe();
	}
}
