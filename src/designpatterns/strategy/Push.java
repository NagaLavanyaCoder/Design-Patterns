package designpatterns.strategy;

public class Push extends Notification{

	public Push(EncriptionStrategy encryptionStratagy, CompressionStrategy compressionStrategy) {
		super(encryptionStratagy, compressionStrategy);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void send() {
		System.out.println("Sending Push Notfication");
		
	}

	

}
