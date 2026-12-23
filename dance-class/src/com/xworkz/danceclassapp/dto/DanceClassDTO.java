package com.xworkz.danceclassapp.dto;

public class DanceClassDTO {
	private String name;
	private String typeDancce;
	private int steps;
	
	public DanceClassDTO() {
		System.out.println(this.getClass().getSimpleName()+" Object is created");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTypeDancce() {
		return typeDancce;
	}

	public void setTypeDancce(String typeDancce) {
		this.typeDancce = typeDancce;
	}

	public int getSteps() {
		return steps;
	}

	public void setSteps(int steps) {
		this.steps = steps;
	}
	@Override
	public String toString()
	{
		return "Dance class-[name="+name+",type="+typeDancce+",steps="+steps+"]";
	}
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return this.steps;
	}
	@Override
	public boolean equals(Object obj) {
		DanceClassDTO dto=(DanceClassDTO)obj;
		if(this.typeDancce==dto.typeDancce)
			return true;
		return false;
	}
}
