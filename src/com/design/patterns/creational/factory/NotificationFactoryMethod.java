package com.design.patterns.creational.factory;

public interface NotificationFactoryMethod {
	Notification createNotification();
	
	//this method is for Template as well
	
	Template createTemplate();
}
