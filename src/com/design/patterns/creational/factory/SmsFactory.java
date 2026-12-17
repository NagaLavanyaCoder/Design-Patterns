package com.design.patterns.creational.factory;

public class SmsFactory implements NotificationFactoryMethod{

	@Override
	public Notification createNotification() {
		// TODO Auto-generated method stub
		return new SmsNotification();
	}

	@Override
	public Template createTemplate() {
		// TODO Auto-generated method stub
		return new SmsTemplate();
	}

}
