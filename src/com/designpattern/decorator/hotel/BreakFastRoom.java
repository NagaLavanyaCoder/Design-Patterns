package com.designpattern.decorator.hotel;

public class BreakFastRoom extends RoomDecorator{

	public BreakFastRoom(Room room) {
		super(room);
	}

	@Override
	public String roomDesc() {
		return room.roomDesc() + " with Breanfast ";
	}

	@Override
	public double getcost() {
		return room.getcost() + 100;
	}

}
