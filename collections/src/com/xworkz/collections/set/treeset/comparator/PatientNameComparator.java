package com.xworkz.collections.set.treeset.comparator;

import java.util.Comparator;

import com.xworkz.collections.set.treeset.comparator.dto.PatientDTO;

public class PatientNameComparator implements Comparator<PatientDTO>{

	@Override
	public int compare(PatientDTO o1, PatientDTO o2) {
		// TODO Auto-generated method stub
		return o1.getPatientName().compareTo(o2.getPatientName());
	}
	
	
	
	
}
//	in main method
//	Collections.sort(collection,new PatientComparator());
//	for(Object obj:collection) {
//		System.out.println();
//	}