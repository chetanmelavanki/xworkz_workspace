package com.xworkz.brtsapp.dto;

public class BrtsDTO {
	private String locaion;
	private int seatNo;
	private String ticketType;
	
	public BrtsDTO() {
		System.out.println(getClass().getSimpleName()+" Object is created");
	}

	public String getLocaion() {
		return locaion;
	}

	public void setLocaion(String locaion) {
		this.locaion = locaion;
	}

	public int getSeatNo() {
		return seatNo;
	}

	public void setSeatNo(int seatNo) {
		this.seatNo = seatNo;
	}

	public String getTicketType() {
		return ticketType;
	}

	public void setTicketType(String ticketType) {
		this.ticketType = ticketType;
	}
	
	@Override
	public String toString()
	{
		return "BRTS-[location="+locaion+",seat no="+seatNo+",ticket type="+ticketType+"]";
	}
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return this.seatNo;
	}
	@Override
	public boolean equals(Object obj) {
		BrtsDTO dto=(BrtsDTO)obj;
		if(this.locaion==dto.locaion)
			return true;
		return false;
	}
}
