package com.singleton;

public class Demo {

	private static Demo instance;
	
	private Demo() {
		System.out.println("Demo : 0-arg Con");
	}
	// static factory method
	public static Demo getInstance() {
		// Singleton Logic
		if(instance == null) instance = new Demo();
		return instance;
	}
	// override object class clone()
	public Object clone() {
		return instance;
	}
}
