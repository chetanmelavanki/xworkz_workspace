package com.xworkz.pgms;

public class ArryaSwapwithout3rd {
	public static void main(String[] args) {
		
		int a[]= {10,20,30,40,50};
		
		a[0]=a[0]+a[4];
		a[4]=a[0]-a[4];
		a[0]=a[0]-a[4];
		
		System.out.println("a[0]"+a[0]+"\n a[4]"+a[4]);
		System.out.println();
	}
}
