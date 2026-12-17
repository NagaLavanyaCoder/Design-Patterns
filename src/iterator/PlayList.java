package iterator;

import java.util.ArrayList;

public class PlayList {
	private ArrayList<String> songs;
	
	public PlayList() {
		songs = new ArrayList<>();
	}
	
	public void addSong(String song) {
		songs.add(song);
	}
	
	public PlaylistIterator iterator(String type) {
		
		switch (type) {
		case "simple" : 
			return new SimplePlaylistIterator(this);		
		case "shuffled" : 
			return new ShufflePlayListIterator(this);
		case "fav" :
			return new  FavoritesPlayListInnterator(this);
		default:
			throw new IllegalArgumentException("Unexpected value: " + type);
		}
		
	}
	
	public ArrayList<String> getSongs() {
		return this.songs;
	}
}
