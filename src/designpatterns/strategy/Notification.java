package designpatterns.strategy;

public abstract class Notification {
	EncriptionStrategy encryptionStratagy;
	CompressionStrategy compressionStrategy;
	
	public Notification(EncriptionStrategy encryptionStratagy, CompressionStrategy compressionStrategy) {
		super();
		this.encryptionStratagy = encryptionStratagy;
		this.compressionStrategy = compressionStrategy;
	}

	abstract void send();
//	void encrypt();
//	void compress();
	
	void endypt() {
		encryptionStratagy.encrypt();
	}
	
	void compress() {
		compressionStrategy.compress();
	}
}
