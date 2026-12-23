package com.xworkz.collections.arraylist;

import java.util.ArrayList;
import java.util.List;

public class ArrayMethods {
	public static void main(String[] args) {
		//array list index value
		List list=new ArrayList();
		
		list.add("banni");
		list.add("oota");
		list.add("oota");
		list.add("maadi");
		
		System.out.println(list.lastIndexOf("banni"));
		System.out.println(list.get(1));
		System.out.println(list.set(1, "manege"));
		System.out.println(list.indexOf("maadi"));
		
		
		for (Object object : list) {
			System.out.println(object);
		}
	}

}
