package com.xworkz.libraryapp.library.ward;

import com.xworkz.libraryapp.library.street.Street;

public class WardNo extends Street {
	public int wardNo;

	public int getWardNo() {
		return wardNo;
	}

	public void setWardNo(int wardNo) {
		this.wardNo = wardNo;
	}

	@Override
	public String toString() {
		return "WardNo [wardNo=" + wardNo + "]";
	}
	
	
	
}
