package com.design.patterns.creational.factory;

public class DeliveryService {
     
	public void sendNotification() {
//		Notification notification =  NotificationFactory.sendNotification("SMS");
//		notification.send();
		
		NotificationFactoryMethod factory = new EmailFactory();
		
		Notification notification = factory.createNotification();
		Template template =  factory.createTemplate();
		notification.send();
		template.format();
		
	}
}
