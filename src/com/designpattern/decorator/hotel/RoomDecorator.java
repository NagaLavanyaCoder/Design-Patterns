package com.designpattern.decorator.hotel;

public abstract class RoomDecorator implements Room{
		Room room;

		public RoomDecorator(Room room) {
			super();
			this.room = room;
		}
		
		
}
