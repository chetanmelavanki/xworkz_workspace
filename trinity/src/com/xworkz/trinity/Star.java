package com.xworkz.trinity;

public class Star {
	public static void main(String[] args) {
		int num=7;
		int mid=(num+1)/2;
		for (int row = 1; row <=num; row++) {
			for (int col = 1; col <=num; col++) {
				if(col==1) {
					System.out.println(" *");
				}
				else if(col==num) {
					System.out.print(" *");
					
				}
				else {
					System.out.println(" ");
				}
			}
			
		}
	}

}
