package com.designpatterns.prototype;

import java.util.ArrayList;
import java.util.List;

public class GameBotCharacters implements Cloneable<GameBotCharacters>{
	private String name;
	private int health; 
	private int attackPower;
	private List<String> weapons;
	public GameBotCharacters(String name, int hralth, int attackPower, List<String> weapons) {

		
		System.out.println("Loading character animations from db...");
		System.out.println("Loading sound effects from db...");
		System.out.println("Preparing AI battle Settings file ....");
		
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO: handle exception
			System.out.println("Error in thread");
		}
		
		this.name = name;
		this.health = hralth;
		this.attackPower = attackPower;
		this.weapons = weapons;
	}
	
	public GameBotCharacters(GameBotCharacters gbc) {
		this.name = gbc.name;
		this.health = gbc.health;
		this.attackPower = gbc.attackPower;
		this.weapons = new ArrayList<String>(gbc.weapons);
	}
	
	

	@Override
	public String toString() {
		return "GameBotCharacters [name=" + name + ", health=" + health + ", attackPower=" + attackPower + ", weapons="
				+ weapons + "]";
	}

	@Override
	public GameBotCharacters customizedCloanable() {
		return new GameBotCharacters(this);
		
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public void setAttackPower(int attackPower) {
		this.attackPower = attackPower;
	}

	public List<String> getWeapons() {
		return weapons;
	}

	public void setWeapons(List<String> weapons) {
		this.weapons = weapons;
	}

	public String getName() {
		return name;
	}

	public int getHealth() {
		return health;
	}

	public int getAttackPower() {
		return attackPower;
	}
	
	
	
}
