package designpatterns.strategy;

public class Sms extends Notification{

	public Sms(EncriptionStrategy encryptionStratagy, CompressionStrategy compressionStrategy) {
		super(encryptionStratagy, compressionStrategy);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void send() {
		// TODO Auto-generated method stub
		System.out.println("Sending sms notification");

	}

	

}
