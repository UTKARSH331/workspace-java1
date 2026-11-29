package com.decoratoe.practice3.design.pattern;

interface Food{
	String getDescription();
	String getCost();
}
class Pizza implements Food{

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return "Pizza";
	}

	@Override
	public String getCost() {
		// TODO Auto-generated method stub
		return "101";
	}
	
}
abstract class FoodDecorator implements Food{
	protected Food f1;

	public FoodDecorator(Food f1) {
		super();
		this.f1 = f1;
	}
	
	
}
class ExtraCheese extends FoodDecorator{

	public ExtraCheese(Food f1) {
		super(f1);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return f1.getDescription() + "currently in ExtraCheese";
	}

	@Override
	public String getCost() {
		// TODO Auto-generated method stub
		return f1.getCost() + "30 for extracheese";
	}
	
}
class Olive extends FoodDecorator{

	public Olive(Food f1) {
		super(f1);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return f1.getDescription() + "it is in olive";
	}

	@Override
	public String getCost() {
		// TODO Auto-generated method stub
		return f1.getCost() + "20 ";
	}
	
}
class Jalapenos extends FoodDecorator{

	public Jalapenos(Food f1) {
		super(f1);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return  f1.getDescription() + "it is in jalpenos";
	}

	@Override
	public String getCost() {
		// TODO Auto-generated method stub
		return f1.getCost() + " + 35";
	}
	
}
class DoublePatty extends FoodDecorator{

	public DoublePatty(Food f1) {
		super(f1);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return f1.getDescription() + "it is in DoublePatty";
	}

	@Override
	public String getCost() {
		// TODO Auto-generated method stub
		return f1.getCost() + "50";
	}
	
}
public class Driver2 {
	public static void main(String[] args) {
		Food f11 = new Pizza();
		
		
		
		f11 = new DoublePatty(f11);
		System.out.println(f11.getDescription());
		System.out.println(f11.getCost());
		
		f11 = new ExtraCheese(f11);
		System.out.println(f11.getDescription());
		System.out.println(f11.getCost());
		
		f11 = new Jalapenos(f11);
		System.out.println(f11.getDescription());
		System.out.println(f11.getCost());
		
		f11 = new Olive(f11);
		System.out.println(f11.getDescription());
		System.out.println(f11.getCost());
	}

}
