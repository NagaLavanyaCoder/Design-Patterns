package behavioiral.observer;

import java.util.ArrayList;
import java.util.List;

public class TheCuriousChannel {
	List<Subscriber> slist = new ArrayList<Subscriber>();
	private String videoTitle;
	private String videoFileName;
	
	public void subscribe(Subscriber sub) {
		slist.add(sub);
	}
	
	
	public void notifysubscribers() {
		for(Subscriber ss : slist) {
			ss.update(this);
		}
	}
	
	public void uploadVideo(String vt, String vfn) {
		this.videoTitle = vt;
		this.videoFileName = vfn;
		System.out.println("video has been uploaded");
		notifysubscribers();
		
		
	}


	public List<Subscriber> getSlist() {
		return slist;
	}


	public void setSlist(List<Subscriber> slist) {
		this.slist = slist;
	}


	public String getVideoTitle() {
		return videoTitle;
	}


	public void setVideoTitle(String videoTitle) {
		this.videoTitle = videoTitle;
	}


	public String getVideoFileName() {
		return videoFileName;
	}


	public void setVideoFileName(String videoFileName) {
		this.videoFileName = videoFileName;
	}
}
