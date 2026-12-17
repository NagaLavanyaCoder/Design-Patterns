package designpatterns.iteratorpattern;

import java.util.ArrayList;

public class PlayList {

	private ArrayList<String> songs;
	
	
	public PlayList() {
		songs = new ArrayList<>();
	}
	
	public void addSong(String song) {
		songs.add(song);
	}
	
	public void playPlayList(boolean shuffle) {
		if(shuffle ) {
			System.out.println("shuffling logic....");
		} else {
			System.out.println("Normal logic");
		}
	}
}
