package com.xworkz.trinity;

import java.util.Scanner;

public class StarPattern {

	public static void main(String[] args) {
		
		
		int start = 1;
		int end = 19;
		int mid = (start+end)/2;
		for (int i = start; i <= end; i++) {
			for (int j = start; j <=end; j++) {
				if(j==mid || i==mid || i==j || i+j==start+end) {
					System.out.print(" *");
				}
				else {
					System.out.print("  ");
				}
				
			}
			System.out.println("");
		}
	}
}
