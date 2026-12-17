package com.designpattern.decorator.hotel;

public class WifiRoom extends RoomDecorator{

	public WifiRoom(Room room) {
		super(room);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String roomDesc() {
		// TODO Auto-generated method stub
		return room.roomDesc() + "with WIFI";
	}

	@Override
	public double getcost() {
		// TODO Auto-generated method stub
		return room.getcost() + 500;
	}

}
