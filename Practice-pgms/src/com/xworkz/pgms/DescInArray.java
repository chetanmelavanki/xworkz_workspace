package com.xworkz.pgms;

public class DescInArray {
	public static void main(String[] args) {
		int a[]= {100,99,1,2,3,78,5};
		
		for (int i = 0; i < a.length; i++) {
			for (int j = i+1; j < a.length; j++) {
				if (a[i]>a[j]) {
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		for (int i = a.length-1; i >=0; i--) {
			System.out.println(a[i]);
		}
	}
}
