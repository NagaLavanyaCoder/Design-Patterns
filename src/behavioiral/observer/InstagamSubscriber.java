package behavioiral.observer;

public class InstagamSubscriber implements Subscriber{
	private String name;
	
	
	@Override
	public void update(TheCuriousChannel channel) {
		// TODO Auto-generated method stub
		System.out.println(this.name +  "  Recieved Notification to Instagra");
		System.out.println(channel.getVideoTitle() + "\t" + channel.getVideoFileName());
	}


	public InstagamSubscriber(String name) {
		super();
		this.name = name;
	}
}
