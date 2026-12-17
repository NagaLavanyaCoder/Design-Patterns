package com.designpatterns.structural.adapter;

public interface PaymentService {
	
//	PayPalGateway pg = new PayPalGateway();
//	RazorPayGateway r = new RazorPayGateway();
//	
//	public String pay(int amount, int customerId) {
//		int result = pg.doTransaction(Double.valueOf(amount), customerId);
//		if(result == 1) {
//			return "SUCCESS";
//		}
//		return "FAILED";
//	
	//}
	
	String pay(int amount, int customerId);
}
