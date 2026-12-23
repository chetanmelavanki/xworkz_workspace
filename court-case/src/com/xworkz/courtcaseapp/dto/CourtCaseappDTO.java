package com.xworkz.courtcaseapp.dto;

public class CourtCaseappDTO {
	private int caseNo;
	private String clientName;
	private String courtName;
	
	public CourtCaseappDTO() {
		System.out.println(getClass().getSimpleName()+" Object is created");
	}

	public int getCaseNo() {
		return caseNo;
	}

	public void setCaseNo(int caseNo) {
		this.caseNo = caseNo;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public String getCourtName() {
		return courtName;
	} 

	public void setCourtName(String courtName) {
		this.courtName = courtName;
	}
	@Override
	public String toString()
	{
		return "Court Case-[case no="+caseNo+",client name="+clientName+",court name="+courtName+"]";
	}
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return this.caseNo;
	}
	@Override
	public boolean equals(Object obj) {
		CourtCaseappDTO dto=(CourtCaseappDTO)obj;
		if(this.clientName==dto.clientName)
			return true;
		return false;
	}
}
