package com.designpattern.decorator.hotel;

public class Main {
	public static void main(String[] args) {
		
		
		Room room = new BasicRoom();
		
		room = new BreakFastRoom(room);
		room = new ExtraBed(room);
		room = new WifiRoom(room);
		
		System.out.println("des ::" + room.roomDesc());
		System.out.println("cost ::" + room.getcost());
	}
}
