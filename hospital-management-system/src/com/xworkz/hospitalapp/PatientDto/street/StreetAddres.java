package com.xworkz.hospitalapp.PatientDto.street;

import com.xworkz.hospitalapp.PatientDto.PatientDTO;

public class StreetAddres extends PatientDTO{
	public PatientDTO patientDTO;
	
	public StreetAddres(PatientDTO patientDTO) {
		this.patientDTO=patientDTO;
	}
	
	
	
	String streetAddress;

	public String getStreetAddress() {
		return streetAddress;
	}

	public void setStreetAddress(String streetAddress) {
		this.streetAddress = streetAddress;
	}

	@Override
	public String toString() {
		return "StreetAddres [patientDTO=" + patientDTO + ", streetAddress=" + streetAddress + "]";
	}
	
	public void getStreetAdrees

}
