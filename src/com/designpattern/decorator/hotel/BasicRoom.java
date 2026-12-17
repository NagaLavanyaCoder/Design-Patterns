package com.designpattern.decorator.hotel;

public class BasicRoom implements Room{

	@Override
	public String roomDesc() {
		// TODO Auto-generated method stub
		return "Basic Room";
	}

	@Override
	public double getcost() {
		// TODO Auto-generated method stub
		return 10;
	}

}
