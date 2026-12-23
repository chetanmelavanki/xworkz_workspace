package com.xworkz.trinity;

import java.util.Scanner;



import java.io.*;

class Occurance {

	static int countOccurrences(String str, String word)
	{
		char[] a = str.toCharArray();


		int count = 0;
		for (int i = 0; i < a.length; i++)
		{

			if (word==a[i])
				count++;
		}

		return count;
	}

	public static void main(String args[])
	{
		String str = "India is my country India India";
		String word = "India";
		System.out.println(countOccurrences(str, word));
	}
}









