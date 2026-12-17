package iterator;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PlayList playList = new PlayList();

		playList.addSong("Song 1");
		playList.addSong("Song 2 Fav");
		playList.addSong("Song 3");
		playList.addSong("Song 4 Fav");
		playList.addSong("Song 5");
		playList.addSong("Song 6");

		System.out.println("Simple Playlist:");
	    PlaylistIterator simpleIterator = playList.iterator("simple");
	    while (simpleIterator.hasNext()) {
	      System.out.println("Playing: " + simpleIterator.next());
	    }

	    // Shuffled Playlist Iterator
	    System.out.println("Shuffled Playlist:");
	    PlaylistIterator shuffledIterator = playList.iterator("shuffled");
	    while (shuffledIterator.hasNext()) {
	      System.out.println("Playing: " + shuffledIterator.next());
	    }

	    // Favorites Playlist Iterator
	    System.out.println("Favorites Playlist:");
	    PlaylistIterator favoritesIterator = playList.iterator("fav");
	    while (favoritesIterator.hasNext()) {
	      System.out.println("Playing: " + favoritesIterator.next());
		}
	}
}
