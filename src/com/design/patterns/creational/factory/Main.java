package com.design.patterns.creational.factory;

public class Main {
		public static void main(String args[]) {
			OrderService orderService = new OrderService();
			orderService.sendNotification();
		
				
			System.out.println("Builder Pattern");
			
			new EmailService().sendWelcomeEmail();
			new UserMigrateService().migrateService();
			new LoginService().registerUser("naga", 18, "naga@gmail.com");
			
			
		
		}
}
