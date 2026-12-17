package com.designpatterns.structural.proxy;

public class Main {
	public static void main(String[] args) throws InterruptedException {
		Video v1 = new ProxyClass("nagalavanya.mpv4");
		Video v2 = new ProxyClass("ajay.mpv4");
		Video v3 = new ProxyClass("surendra.mpv4");
		Video v4 = new ProxyClass("lakshmi.mpv4");

		
		v1.play();
		v2.play();
		v3.play();
		v4.play();
	}
}
