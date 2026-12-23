package com.xworkz.railwaystationapp.dto;

public class RailwayStationDTO {
	private int platFormNo;
	private String trainNo;
	private String trainName;
	
	public RailwayStationDTO() {
		System.out.println(this.getClass().getSimpleName()+" Object is created");
	}

	public int getPlatFormNo() {
		return platFormNo;
	}

	public void setPlatFormNo(int platFormNo) {
		this.platFormNo = platFormNo;
	}

	public String getTrainNo() {
		return trainNo;
	}

	public void setTrainNo(String trainNo) {
		this.trainNo = trainNo;
	}

	public String getTrainName() {
		return trainName;
	}

	public void setTrainName(String trainName) {
		this.trainName = trainName;
	}
	@Override
	public String toString()
	{
		return "Railway station-[name="+trainName+",platform no="+platFormNo+",train name="+trainName+"]";
		
	}
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return this.platFormNo;
	}
	@Override
	public boolean equals(Object obj) {
		RailwayStationDTO dto=(RailwayStationDTO)obj;
		if(this.trainName==dto.trainName)
			return true;
		return false;
	}

}
