package com.xworkz.pgms;

public class PrimeInArray {
	public static void main(String[] args) {
		int rr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		boolean flag = true;
		for (int i = 1; i < rr.length; i++) {
			flag = true;
			if (rr[i] > 1) {
				for (int j = 2; j < rr[i]; j++) {
					if (rr[i] % j == 0) {
						flag = false;
						break;
					}
				}
			}
			if (flag == true) {
				System.out.println(rr[i]);
			}
		}
	}
}
