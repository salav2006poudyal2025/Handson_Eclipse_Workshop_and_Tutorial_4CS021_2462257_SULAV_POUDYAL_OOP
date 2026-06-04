package aaajakotutorial;

public class Car {
	
	 public String color;
	 public int wheel=4;
	 public double price = 2000000;
	 
public static void main(String[] args) {
		Car car=new Car();
		car.color="white";
		System.out.println("color of a car:"+car.color);
		System.out.println("price of car:"+car.price);
		System.out.println("number of wheel:"+car.wheel);
	}

}
