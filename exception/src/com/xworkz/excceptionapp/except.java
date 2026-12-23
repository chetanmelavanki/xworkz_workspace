package com.xworkz.excceptionapp;

public class except {
	public static void main(String[] args) {
		try {
		int a[]= {1,2,3,4,5};
		
		System.out.println(a[0]);
			Class.forName("com.xworkz.excceptionapp.except");
		}
		
		catch(Exception pitti){
				pitti.printStackTrace();
			System.out.println(" cannot acces out of index element");
		}
	}

}
