package com.xwrokz.voteridapp.dto;

public class VoterIdDTO {
	private String voterId;
	private String name;
	private int age;
	
	public VoterIdDTO() {
		System.out.println(getClass().getSimpleName()+" Object is created");
	}

	public String getVoterId() {
		return voterId;
	}

	public void setVoterId(String voterId) {
		this.voterId = voterId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "voter id-[voter id name="+name +", voter id="+voterId+",voter age="+age+"]";
	}
	
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return this.age;
	}
	@Override
	public boolean equals(Object obj) {			
		VoterIdDTO dto = (VoterIdDTO)obj;
		if(this.name==dto.name)
			return true;
		return false;
	}
	
	
}
