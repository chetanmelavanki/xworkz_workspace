package com.xworks.hospitalapp;

import com.xworks.hospitalapp.dto.HospitalDTO;

public class HospitalUtil {
	public static void main(String[] args) {
		HospitalDTO hospital=new HospitalDTO();
		
		hospital.setPatientName("ganesg (gg)");
		hospital.setPatientId(1);
		hospital.setBedNo(5);
		
		
		HospitalDTO hospital1=new HospitalDTO();
		
		hospital1.setPatientName("pradeep");
		hospital1.setPatientId(2);
		hospital1.setBedNo(6);
		
		System.out.println(hospital1);
		System.out.println(hospital);
		System.out.println(hospital.hashCode());
		System.out.println(hospital.equals(hospital1));
	}

}
