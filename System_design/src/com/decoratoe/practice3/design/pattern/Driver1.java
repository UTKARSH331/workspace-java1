package com.decoratoe.practice3.design.pattern;
 
interface Character{
	String getAbilities();
}

class Mario implements Character{

	@Override
	public String getAbilities() {
		// TODO Auto-generated method stub
		return "Mario";
	}
	
}
abstract class CharacterDecorator implements  Character{
	protected Character character;

	public CharacterDecorator(Character character) {
		super();
		this.character = character;
	}
	
}
class heightUp extends CharacterDecorator{
 
	public heightUp(Character character ) {
		super(character );
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getAbilities() {
		// TODO Auto-generated method stub
		return character.getAbilities() + "heightUp abilities ";
	}
	
}

class StarPower extends CharacterDecorator{

	public StarPower(Character character) {
		super(character);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getAbilities() {
		// TODO Auto-generated method stub
		return character.getAbilities() + "starPower added ";
	}
	
}

class FirePower extends CharacterDecorator{

	public FirePower(Character character) {
		super(character);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getAbilities() {
		// TODO Auto-generated method stub
		return character.getAbilities() + " added firepower";
	}
	
}
public class Driver1{
	public static void main(String[] args) {
		Character mario = new Mario();
		System.out.println("mario : Basic Character " + mario.getAbilities());
		mario = new heightUp(mario);
		System.out.println("after heightUp : " + mario.getAbilities());
		mario = new StarPower(mario);
		System.out.println("after starPower : " + mario.getAbilities());
		mario = new  FirePower(mario);
		System.out.println("after firepower : " + mario.getAbilities());
		
	}
}