package com.design.patterns.creational.factory;

public class UserMigrateService {
	public void migrateService() {
		//User user = new User("naga", 35, "naga@gamil.com");
//		System.out.println("user migrated ->"+ user);

	
		UserBuilder builder = new UserBuilder();
		
		
		builder.setAge(18).setName("Ajay").setEmail("ajay@gmail.com");
		
		User user = new User(builder);
		
		System.out.println("user migrated ->"+ user);

	}
}
