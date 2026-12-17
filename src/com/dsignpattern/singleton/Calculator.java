package com.dsignpattern.singleton;

public class Calculator {
	int a;
	int b;
	
	private static Calculator obj;
	
	public int sum() {
		return a + b;
	}
	
	private Calculator() {
		// TODO Auto-generated constructor stub
		
		System.out.println("Instance created");
	}
	
	
	public static Calculator getInstance() {
		
		if(obj == null) {
			synchronized (Calculator.class) {
				if(obj == null) {
					obj = new Calculator();
				}
			}

		}
		return obj;
	}
}
