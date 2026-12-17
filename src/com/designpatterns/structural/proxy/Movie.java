package com.designpatterns.structural.proxy;

public class Movie implements Video{

	private String fileName;
	
	
	@Override
	public void play() {
		System.out.println("video is playing " + fileName);
		
	}
	public Movie(String fileName) throws InterruptedException {
		super();
		System.out.println("Object is created");
		this.fileName = fileName;
		loadVideo();
	}
	private void loadVideo() throws InterruptedException {
		// TODO Auto-generated method stub
		System.out.println("loading vvideo from server");
		Thread.sleep(4000);
	}

}
