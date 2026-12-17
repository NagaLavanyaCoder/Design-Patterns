package com.designpattterns.structural.decorator;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pizza pizza = new MargheritaPizza();
		
		System.out.println( "dscription ::" + pizza.getDescription());
		System.out.println("cost::" + pizza.getCost());
		
		pizza = new CheezDecorator(pizza);
		
		System.out.println( "dscription ::" + pizza.getDescription());
		System.out.println("cost::" + pizza.getCost());
		
		pizza = new MushroomDecorator(pizza);
		System.out.println( "dscription ::" + pizza.getDescription());
		System.out.println("cost::" + pizza.getCost());
		
		pizza = new OlivesDecorator(pizza);
		
		System.out.println( "dscription ::" + pizza.getDescription());
		System.out.println("cost::" + pizza.getCost());
		
		
	}

}
