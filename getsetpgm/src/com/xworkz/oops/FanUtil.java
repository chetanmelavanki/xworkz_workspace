package com.xworkz.oops;

import com.xworkz.oops.constructorchain.Fan;
import com.xworkz.oops.constructorchain.TableFan;

public class FanUtil {
	public static void main(String[] args) {
		
		Fan fan=new Fan((byte)4,"usha","white");
		System.out.println(fan);
		
		System.out.println("--------------------------------");
		
		TableFan tfan=new TableFan((byte)4,"chetan");
		System.out.println(tfan);
		
		
	}

}
