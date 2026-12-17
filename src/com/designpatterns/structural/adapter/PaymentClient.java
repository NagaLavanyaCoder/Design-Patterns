package com.designpatterns.structural.adapter;

public class PaymentClient {
	PaymentService payment;
	
	
	
	public PaymentClient(PaymentService payment) {
		super();
		this.payment = payment;
	}



	public void makePayment() {
		String result = payment.pay(100, 123);
		
		
		if("SUCCESS".equals(result)) {
			System.out.println("Payment done successfylly");
		} else {
			System.out.println("Payment failed");
		}
	}
}
