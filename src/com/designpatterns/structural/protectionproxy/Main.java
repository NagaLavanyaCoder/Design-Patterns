package com.designpatterns.structural.protectionproxy;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Database db = new DatabaseProxy("ADMIN");
		db.delete();
	}

}
