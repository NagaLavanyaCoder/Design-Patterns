package com.designpatterns.structural.adapter;

public class PaypalAdapter implements PaymentService{

	PayPalGateway pg;

	
	public PaypalAdapter(PayPalGateway pg) {
		super();
		this.pg = pg;
	}


	
	
	@Override
	public String pay(int amount, int customerId) {
		// TODO Auto-generated method stub
		int res = pg.doTransaction(Double.valueOf(amount), customerId);
		if(res == 1) {
			return "SUCCESS";
		}
		return "FAILDE";
	}
	

}
