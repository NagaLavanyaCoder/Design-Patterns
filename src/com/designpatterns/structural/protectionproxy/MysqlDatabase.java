package com.designpatterns.structural.protectionproxy;

public class MysqlDatabase implements Database{

	@Override
	public void delete() {
		// TODO Auto-generated method stub
		System.out.println("user has been deleted");
	}

}
