package com.design.patterns.creational.factory;

import java.util.ArrayList;
import java.util.List;

public class NotificationFactory {
	Notification notification;
	public static Notification sendNotification(String type) {
		if(type.equals("EMAIL")) {
			return new EmailNotification();
		} else if("SMS".equals(type)) {
			return new SmsNotification();
		} else {
			throw new IllegalArgumentException("Invalid type");
		}
		
	}
	
	public static List<Notification> sendNotification(List<String> types) {
		List<Notification> notification = new ArrayList<Notification>();
		
		
		for(String type : types) {
			if ("EMAIL".equals(type)) {
				notification.add(new EmailNotification());
			} else if("SMS".equals(type)) {
				notification.add(new SmsNotification());
			} else {
				throw new IllegalArgumentException("Invalid type");
			}
		}
		
		return notification;
	}
}
