package com.designpatterns.structural.proxy;

public class ProxyClass implements Video{

	String filename;
	
	private Video video;
	
	@Override
	public void play() throws InterruptedException {
		// TODO Auto-generated method stub
		if(video == null) {
			video = new Movie(filename);
		}
		video.play();
	}
	public ProxyClass(String filename) {
		super();
		System.out.println("Proxy object is created");
		this.filename = filename;
	}
    
}
