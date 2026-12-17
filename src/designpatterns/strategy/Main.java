package designpatterns.strategy;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Notification email = new Email(new ASEEncription(), new GZIP());
		
		Notification sms = new Sms(new ASEEncription(), new GZIP());
		
		Notification push = new Push(new RSEEncryption(), new ZIP());
		
		email.send();
		email.endypt();
		email.compress();
		
		sms.send();
		sms.endypt();
		sms.compress();
		
		
		push.send();
		push.endypt();
		push.compress();
	}

}
