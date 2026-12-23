package com.xworkz.libraryapp.library.street;

public class Street {
	public String StreetName;

	public String getStreetName() {
		return StreetName;
	}

	public void setStreetName(String streetName) {
		StreetName = streetName;
	}

	@Override
	public String toString() {
		return "Street [StreetName=" + StreetName + "]";
	}
	
	
}
