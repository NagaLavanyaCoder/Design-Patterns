package com.design.patterns.creational.factory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OrderService {
//	SmsNotification smsnotification = new SmsNotification();
//	EmailNotification emailnotification  = new EmailNotification();
//	
//	public void sendSmsNotificationn() {
//		smsnotification.send();
//	}
//	
//	
//	public void sendEmailNotification() {
//		
//		emailnotification.send();
//	}
	
	
//	Notification notification;
//	
//	public void sendNotification(String type) {
//		if(type.equals("EMAIL")) {
//			notification = new EmailNotification();
//		} else if("SMS".equals(type)) {
//			notification = new SmsNotification();
//		}
//		
//		notification.send();
//	}
	
	public void sendNotification() {
		Notification notification = NotificationFactory.sendNotification("EMAIL");
		
		notification.send();
		
		List<Notification> notification2 = NotificationFactory.sendNotification(new ArrayList<>(Arrays.asList("EMAIL","SMS")));
		
		for(Notification notification_type : notification2) {
			notification_type.send();
		}
	}
}


/* 1. problem is OrderService is tightly coupled with sms and email classes
   If we get any new notification, we need to add one more method here in the client it self, along with class whatsapp Notification
   
   2. by adding an interface with the send method we are avoiding the problem of tight 
   coupling but still object creation part is in client which is order service.
   
   3.so we create on factory which creates the object and sends to the 
   client based on the client type.
*/