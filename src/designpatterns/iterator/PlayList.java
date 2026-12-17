package designpatterns.iterator;

import java.util.ArrayList;

public class PlayList {
	private ArrayList<String> songs;
	
	public PlayList() {
		songs = new ArrayList<>();
	}
	
	public void addSong(String song) {
		songs.add(song);
	}
	
	public void playList() {
		for(int i = 0;i < songs.size();i++) {
			System.out.println(songs.get(i));
		}
	}
}
