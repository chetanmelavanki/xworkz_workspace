package com.xworkz.brtsapp;

import com.xworkz.brtsapp.dto.BrtsDTO;

public class BrtsUtil {
	public static void main(String[] args) {
		BrtsDTO brts=new BrtsDTO();
		
		brts.setLocaion("hubli");
		brts.setSeatNo(1);
		brts.setTicketType("classic");
		
		
		
		BrtsDTO brts1=new BrtsDTO();
		
		brts1.setLocaion("bglore");
		brts1.setSeatNo(2);
		brts1.setTicketType("qr");
		
		System.out.println(brts1);
		System.out.println(brts);
		
		System.out.println(brts.hashCode());
		System.out.println(brts.equals(brts1));
		
		
	}

}
