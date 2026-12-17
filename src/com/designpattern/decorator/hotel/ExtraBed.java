package com.designpattern.decorator.hotel;

public class ExtraBed extends RoomDecorator{

	public ExtraBed(Room room) {
		super(room);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String roomDesc() {
		// TODO Auto-generated method stub
		return room.roomDesc() + " with extra bed";
	}

	@Override
	public double getcost() {
		// TODO Auto-generated method stub
		return room.getcost();
	}

}
