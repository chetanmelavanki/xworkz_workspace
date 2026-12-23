package com.xworkz.abstractionapp;

public class TubeLightImpl implements Switch{

	@Override
	public void sOn( ) {
		// TODO Auto-generated method stub
		System.out.println("TubeLight is turned ON");
	}

	@Override
	public void sOff() {
		// TODO Auto-generated method stub
		System.out.println("TubeLight is turned OFF");
	}

}


//public class TubeLightImpl extends Switch{
//
//	@Override
//	public void sOn( ) {
//		// TODO Auto-generated method stub
//		System.out.println("TubeLight is turned ON");
//	}
//
//	@Override
//	public void sOff() {
//		// TODO Auto-generated method stub
//		System.out.println("TubeLight is turned OFF");
//	}

//}
