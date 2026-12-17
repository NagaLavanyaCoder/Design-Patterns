package iterator;

public class SimplePlaylistIterator implements PlaylistIterator{
	
	private int index;
	private PlayList playList;
	
	public SimplePlaylistIterator(PlayList playlist) {
		this.playList = playlist;
		this.index = 0;
	}
	
	@Override
	public boolean hasNext() {
		return index < playList.getSongs().size();
	}

	@Override
	public String next() {
		return playList.getSongs().get(index++);
	}

}
