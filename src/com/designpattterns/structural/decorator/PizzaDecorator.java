package com.designpattterns.structural.decorator;

public abstract class PizzaDecorator implements Pizza{
	Pizza pizza;

	public PizzaDecorator(Pizza pizza) {
		super();
		this.pizza = pizza;
	}


	

}
