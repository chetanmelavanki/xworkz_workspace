package com.xworkz.memko;

import java.io.FileWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Memko {

	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		try {
		System.out.println("enter name");
		String name=sc.next();
		System.out.println("enter id");
		int id=sc.nextInt();
		System.out.println("enter phone  num");
		long num=sc.nextLong();
		

		FileWriter archivo = new FileWriter("C:\\Users\\cheta\\OneDrive\\Desktop\\x workz space work\\coreJava\\hello.txt");
		archivo.write(String.format("%20s %20s %20s \r\n", "Employe Name", "Emplye Id","Employe Phone num"));
		archivo.write(String.format("%20s %20s %20s ", "("+name+")", "("+id+")","("+num+")"));
		archivo.flush();
		archivo.close();
		}catch (InputMismatchException e) {
			System.out.println("give correct input");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}