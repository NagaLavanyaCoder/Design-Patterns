package com.designpatterns.prototype;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long startTime = System.currentTimeMillis();
		GameBotCharacters g1 = new GameBotCharacters("a", 100, 0, new ArrayList<String>(Arrays.asList("Rifer")));
		GameBotCharacters g2 = g1.customizedCloanable() ;
		g2.setName("b2");
		GameBotCharacters g3 = g1.customizedCloanable();
		g3.setName("b3");
		GameBotCharacters g4 = g1.customizedCloanable();
		g4.setName("b4");
		GameBotCharacters g5 = g1.customizedCloanable();
		g5.setName("b5");
		GameBotCharacters g6 = g1.customizedCloanable();
		g6.setName("b6");
		List<String> weapons = g6.getWeapons();
		weapons.add("Sniper");

		long  endTime = System.currentTimeMillis();
		
		System.out.println("Total TIME TAKEN" + (endTime - startTime ));
		
		System.out.println(g2);
		
		System.out.println(g4);
		
		System.out.println(g6);
	}

}
