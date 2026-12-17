package iterator;

public class FavoritesPlayListInnterator implements PlaylistIterator{
	private int index;
	private PlayList playList;
	
	public FavoritesPlayListInnterator(PlayList list) {
		this.playList = list;
		this.index = 0;
	}

	@Override
	public boolean hasNext() {
		while(index < playList.getSongs().size()) {
			if(playList.getSongs().get(index).contains("Fav")) {
				return true;
			}
			index++;
		}
		return false;
		
	}

	@Override
	public String next() {
		return playList.getSongs().get(index++);
	}
	
	
	
}
