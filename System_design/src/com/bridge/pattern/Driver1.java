package com.bridge.pattern;

interface Engine{
	void start();
}

class PetrolEngine implements Engine{

	@Override
	public void start() {
		System.out.println("it is a petrol engine");
		
	}
	
}

class Desiel implements Engine{

	@Override
	public void start() {
		System.out.println("it is a petrol engine");
		
	}
	
}

class ElectricalEngine implements Engine{

	@Override
	public void start() {
		System.out.println("it is a Electrical engine");
		
	}
	
}
abstract class Car{
	protected Engine engine;

	public Car(Engine engine) {
		super();
		this.engine = engine;
	}
	public abstract void Drive();
}
class Seden extends Car{

	public Seden(Engine engine) {
		super(engine);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void Drive() {
		engine.start();
	 System.out.println("Driving a Sedan on the highway");	
	}
	
}
class Scootty extends Car{

	public Scootty(Engine engine) {
		super(engine);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void Drive() {
		engine.start();
		 System.out.println("Driving a Scootty on the highway");	
	}
	
}
public class Driver1 {
	public static void main(String[] args) {
		 Engine e1 = new  PetrolEngine();
		 Car c1 = new Seden(e1);
		 c1.Drive();
		 
		 e1 = new Desiel();
		Car c22 = new Scootty(e1);
		 c22.Drive();
	}

}
