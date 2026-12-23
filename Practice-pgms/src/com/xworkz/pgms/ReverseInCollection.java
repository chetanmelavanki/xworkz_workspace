package com.xworkz.pgms;

import java.util.ArrayList;

public class ReverseInCollection {
	public static void main(String[] args) {
		ArrayList a=new ArrayList<>();
		a.add(1);
		a.add(2);
		a.add(3);
		a.add(5);
		System.out.println(a);
		
		for(int i=a.size()-1;i>=0;i--) {
			System.out.println(a.get(i));
		}
	}
}
