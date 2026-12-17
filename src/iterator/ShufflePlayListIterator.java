package iterator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;

public class ShufflePlayListIterator implements PlaylistIterator{
	private int index;
	private PlayList playList;
	private ArrayList<String> shuffledSongs;
	
	public ShufflePlayListIterator(PlayList list)  {
		this.playList = list;
		this.shuffledSongs = new ArrayList<>(playList.getSongs());
		Collections.shuffle(shuffledSongs);
		this.index = 0;
		
	}
	
	@Override
	public boolean hasNext() {
		return index < shuffledSongs.size();
	}

	@Override
	public String next() {
		return shuffledSongs.get(index++);
	}

}
