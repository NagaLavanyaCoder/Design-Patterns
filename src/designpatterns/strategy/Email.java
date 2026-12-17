package designpatterns.strategy;

public class Email extends Notification{

	public Email(EncriptionStrategy encryptionStratagy, CompressionStrategy compressionStrategy) {
		super(encryptionStratagy, compressionStrategy);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void send() {
		// TODO Auto-generated method stub
		System.out.println("Sending email notification");

	}

	

}
