package com.design.patterns.creational.factory;

public class LoginService {
	public void registerUser(String name, int age, String email) {
//		User user = new User(name, age, email);
//		System.out.println("User Registered Successfully"+ user);
	
	UserBuilder builder = new UserBuilder();
	
	builder.setAge(23).setName("Lakshmi").setEmail("lakshmi@gmail.com");
	
	User user = new User(builder);
	
	System.out.println("Rgistered Successfully" + user);
	
	}
}
