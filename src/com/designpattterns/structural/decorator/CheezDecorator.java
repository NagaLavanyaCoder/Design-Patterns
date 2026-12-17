package com.designpattterns.structural.decorator;

public class CheezDecorator extends PizzaDecorator{

	public CheezDecorator(Pizza pizza) {
		super(pizza);
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return pizza.getDescription() + "Cheeze";
	}

	@Override
	public int getCost() {
		// TODO Auto-generated method stub
		return pizza.getCost() + 50;
	}

}
