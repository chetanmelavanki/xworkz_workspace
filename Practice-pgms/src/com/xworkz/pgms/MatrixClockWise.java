package com.xworkz.pgms;

public class MatrixClockWise {
	public static void main(String[] args) {
		int matrix[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		System.out.println("before roatating matrix");
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("after rotating 90 clockwise ");
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 2; j >= 0; j--) {
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println();
		}
	}
}
