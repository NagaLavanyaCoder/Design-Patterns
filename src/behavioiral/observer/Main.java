package behavioiral.observer;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long startTime = System.currentTimeMillis();
		
		YoutubeSubscriber sub1 = new YoutubeSubscriber("naman", 1);
		YoutubeSubscriber sub2 = new YoutubeSubscriber("hai", 12);
		YoutubeSubscriber sub3 = new YoutubeSubscriber("hello", 14);
		YoutubeSubscriber sub4 = new YoutubeSubscriber("welocme", 91);

		InstagamSubscriber i1 = new InstagamSubscriber("Naga");
		InstagamSubscriber i2 = new InstagamSubscriber("Ajay");
		InstagamSubscriber i3 = new InstagamSubscriber("Surendra");
		InstagamSubscriber i4 = new InstagamSubscriber("Lakshmi");
		InstagamSubscriber i5 = new InstagamSubscriber("jhon");  
		
		
		TheCuriousChannel thec = new TheCuriousChannel();
		thec.subscribe(sub1);
		thec.subscribe(sub2);
		thec.subscribe(sub3);
		thec.subscribe(sub4);
		
		thec.subscribe(i1);
		thec.subscribe(i2);
		thec.subscribe(i3);
		thec.subscribe(i4);
		thec.subscribe(i5);
		
		thec.uploadVideo("java", "java.pdf");
		long endtime = System.currentTimeMillis();
		System.out.println(endtime - startTime);
	}

}
