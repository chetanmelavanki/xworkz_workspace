package com.xworkz.trinity;

public class Substring {
	public static String insertString(String origString,String StringToBeInserted,int index) {
		String newString=origString.substring(0, index+1)+ StringToBeInserted+ origString.substring(index+1);
		return newString;
	}
	public static void main(String[] args) {
		String origString="India";
		String StringToBeInserted="country";
		int Index=2;
		
		System.out.println("Original string:" + origString);
		System.out.println("String to be inserted:" +StringToBeInserted);
		System.out.println("modified String:"+insertString(origString,StringToBeInserted,Index));
	}
}
