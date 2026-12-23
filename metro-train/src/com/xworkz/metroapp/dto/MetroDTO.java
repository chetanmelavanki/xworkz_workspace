package com.xworkz.metroapp.dto;

public class MetroDTO {
	private String metroName;
	private String location;
	private String engineType;
	private int trainNo;
	
	public MetroDTO() {
		System.out.println(this.getClass().getSimpleName()+" Object is created");
	}

	public String getMetroName() {
		return metroName;
	}

	public void setMetroName(String metroName) {
		this.metroName = metroName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getEngineType() {
		return engineType;
	}

	public void setEngineType(String engineType) {
		this.engineType = engineType;
	}
	public int getTrainNo() {
		return trainNo;
	}
	public void setTrainNo(int trainNo) {
		this.trainNo = trainNo;
	}
	@Override
	public String toString()
	{
		return "metro - [metro name="+metroName+",metro location="+location+",engine type="+engineType+"]";
		
	}
	
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return this.trainNo;
	}
	@Override
	public boolean equals(Object obj) {
		MetroDTO dto=(MetroDTO)obj;
		if(this.engineType==dto.engineType)
			return true;
		return false;
	}

}
