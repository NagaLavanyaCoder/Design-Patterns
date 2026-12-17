package com.designpattterns.structural.decorator;

public class OlivesDecorator extends PizzaDecorator{

	public OlivesDecorator(Pizza pizza) {
		super(pizza);
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return pizza.getDescription() + " Olivs";
	}

	@Override
	public int getCost() {
		// TODO Auto-generated method stub
		return pizza.getCost() + 100;
	}

}
