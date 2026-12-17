package com.design.patterns.creational.factory;

public class EmailFactory implements NotificationFactoryMethod {

	@Override
	public Notification createNotification() {
		// TODO Auto-generated method stub
		return new EmailNotification();
	}

	@Override
	public Template createTemplate() {
		// TODO Auto-generated method stub
		return new EmailTemplate();
	}

}
