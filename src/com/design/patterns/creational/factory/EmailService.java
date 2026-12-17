package com.design.patterns.creational.factory;

public class EmailService {
	public void sendWelcomeEmail() {
//		User user = new User("naga", 35, "naga@gamil.com");
//		System.out.println("Welcome email sent to ->" + user);
		
		UserBuilder builder = new UserBuilder();
		
		builder.setAge(23).setName("Lakshmi").setEmail("lakshmi@gmail.com");
		
		User user = new User(builder);
		
		System.out.println("email sent  Successfully" + user);
		
		User userdata = new UserBuilder()
							.setAge(100)
							.setName("haha")
							.setEmail("haha@gmail.com")
							.build();
		
		System.out.println("updated code" + userdata);
	}
}
