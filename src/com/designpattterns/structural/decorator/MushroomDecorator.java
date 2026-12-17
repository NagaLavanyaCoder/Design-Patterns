package com.designpattterns.structural.decorator;

public class MushroomDecorator extends PizzaDecorator{

	public MushroomDecorator(Pizza pizza) {
		super(pizza);
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return pizza.getDescription() + "Mushroom";
	}

	@Override
	public int getCost() {
		// TODO Auto-generated method stub
		return pizza.getCost() + 100;
	}

}
