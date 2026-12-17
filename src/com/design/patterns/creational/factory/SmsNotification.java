package com.design.patterns.creational.factory;

public class SmsNotification implements Notification{

	@Override
	public void send() {
		System.out.println("Sending SMS Notification");
		
	}
	
}
