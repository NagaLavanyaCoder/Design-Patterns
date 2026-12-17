package com.designpatterns.structural.protectionproxy;

public class DatabaseProxy implements Database{

	Database db;
	private String role;
	
	
	@Override
	public void delete() {
		// TODO Auto-generated method stub
		if("ADMIN".equals(role)) {
			db.delete();
		} else {
			System.out.println("access has been denied");
		}
		
	}
	
	public DatabaseProxy(String role) {
		this.db = new MysqlDatabase();
		this.role = role;
	}
	
	

}
