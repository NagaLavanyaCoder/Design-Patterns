package com.designpatterns.structural.adapter;

public class Main {
  public static void main(String args[]) {
	// PaymentClient p = new PaymentClient();
	
	// p.makePayment();
	  
	  new PaymentClient(new RazorPayAdapter(new RazorPayGateway())).makePayment();
	  
  }
}
