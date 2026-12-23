package com.xworkz.collections.set.treeset ;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import com.xworkz.collections.dto.SampleDTO;

public class TreeExampleTester {
	public static void main(String[] args) {
		
		Set set=new TreeSet();                                       
		SampleDTO dto=new SampleDTO(1);
		set.add(dto);
		
		set.add(new SampleDTO(2));
		set.add(new SampleDTO(3));
		
		System.out.println();
		
		
		for (Object object : set) {
			System.out.println(object);
		}
		
		
	
	}

}
