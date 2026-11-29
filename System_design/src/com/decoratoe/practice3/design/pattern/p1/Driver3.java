package com.decoratoe.practice3.design.pattern.p1;

interface Character{
	String getAbilities();
	String  getPower();
}

class Warrior implements Character{

	@Override
	public String getAbilities() {
		// TODO Auto-generated method stub
		return "abilities of a warrior";
	}

	@Override
	public String getPower() {
		// TODO Auto-generated method stub
		return "power of a warrior";
	}
	
}

abstract class CharacterDecorator1 implements Character{
	protected Character character;

	public CharacterDecorator1(Character character) {
		super();
		this.character = character;
	}
	
}
 class Helmet extends CharacterDecorator1{

	public Helmet(Character character) {
		super(character);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getAbilities() {
		// TODO Auto-generated method stub
		return " abilities added by helmet : " + character.getAbilities();
	}

	@Override
	public String getPower() {
		// TODO Auto-generated method stub
		return  " power added by Helmet : " + character.getPower();
	}
	 
 }
 
 class Armor extends CharacterDecorator1{

		public Armor(Character character) {
			super(character);
			// TODO Auto-generated constructor stub
		}

		@Override
		public String getAbilities() {
			// TODO Auto-generated method stub
			return " abilities added by Armor : " + character.getAbilities();
		}

		@Override
		public String getPower() {
			// TODO Auto-generated method stub
			return  " power added by Armor : " + character.getPower();
		}
		 
	 }
 class Weapon extends CharacterDecorator1{

		public Weapon(Character character) {
			super(character);
			// TODO Auto-generated constructor stub
		}

		@Override
		public String getAbilities() {
			// TODO Auto-generated method stub
			return " abilities added by Weapon : " + character.getAbilities();
		}

		@Override
		public String getPower() {
			// TODO Auto-generated method stub
			return  " power added by Weapon : " + character.getPower();
		}
		 
	 }
 
 class MagicPower extends CharacterDecorator1{

		public MagicPower(Character character) {
			super(character);
			// TODO Auto-generated constructor stub
		}

		@Override
		public String getAbilities() {
			// TODO Auto-generated method stub
			return " abilities added by MagicPower : " + character.getAbilities();
		}

		@Override
		public String getPower() {
			// TODO Auto-generated method stub
			return  " power added by MagicPower : " + character.getPower();
		}
		 
	 }


public class Driver3 {
	
	public static void main(String[] args) {
		Character c11 = new Warrior();
		System.out.println(" : c11 from the warrior Abilities() : "+ c11.getAbilities());
		System.out.println(" : c11 from the warrior Power() : "+ c11.getPower());
		
		c11 = new MagicPower(c11);
		System.out.println(" : c11 from the MagicPower Abilities() : "+ c11.getAbilities());
		System.out.println(" : c11 from the MagicPower Power() : "+ c11.getPower());
		
		c11 = new Weapon(c11);
		System.out.println(" : c11 from the Weapon Abilities() : "+ c11.getAbilities());
		System.out.println(" : c11 from the Weapon Power() : "+ c11.getPower());
		
		
	}
	

}
