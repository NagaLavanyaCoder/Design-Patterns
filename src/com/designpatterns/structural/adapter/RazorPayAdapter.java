package com.designpatterns.structural.adapter;

public class RazorPayAdapter implements PaymentService{

	
	RazorPayGateway rg;
	
	
	public RazorPayAdapter(RazorPayGateway rg) {
		super();
		this.rg = rg;
	}


	@Override
	public String pay(int amount, int customerId) {
		// TODO Auto-generated method stub
		boolean result = rg.perormRazorpaytransaction(Double.valueOf(amount), Double.valueOf(customerId));
		
		if(result) {
			return "SUCCESS";
		}
		return "FAILED";
	}

}
