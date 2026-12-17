package behavioiral.observer;

public class YoutubeSubscriber implements Subscriber{
	private String name;
	private int id;
	public YoutubeSubscriber(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}
	
	public void update(TheCuriousChannel tt) {
		System.out.println(this.name + "  recieved notification to youtube");
		System.out.println("TITLE ::" + tt.getVideoTitle());
		System.out.println("FILE NAME::" + tt.getVideoFileName());
	}
	
}
