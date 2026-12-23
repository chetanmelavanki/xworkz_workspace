package com.xworks.hospitalapp.dto;

public class HospitalDTO {
	private String patientName;
	private int patientId;
	private int bedNo;
	
	public HospitalDTO() {
		System.out.println(this.getClass().getSimpleName()+" Object is created");
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public int getPatientId() {
		return patientId;
	}

	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}

	public int getBedNo() {
		return bedNo;
	}

	public void setBedNo(int bedNo) {
		this.bedNo = bedNo;
	}
	@Override
	public String toString() {
		return "Hospital -[patient name="+patientName+",patient id="+patientId+",bed no="+bedNo+"]";
	}
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return this.patientId;
	}
	@Override
	public boolean equals(Object obj) {
		HospitalDTO dto=(HospitalDTO)obj;
		if(this.hashCode()==dto.bedNo)
			return true;
		return false;
	}

}
