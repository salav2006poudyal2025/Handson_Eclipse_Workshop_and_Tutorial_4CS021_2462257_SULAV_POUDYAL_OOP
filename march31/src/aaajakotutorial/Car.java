package aaajakotutorial;

abstract class vehicle{
	abstract void wheel();//abstract
	void display() {System.out.println("color");}//non-abstract
	vehicle(){System.out.println("default constructor of an abstract class");}
	static void brake() {System.out.println("static method");}//static method
	final void display1() {System.out.println("final method");}//final method
}

public class Car extends vehicle {
public static void main(String[] args) {
//	vehicle v= new vehicle ();// can't instantiate abstract class
	Car c = new Car();//object of a concrete/child class
	c.display();//calling non-abstract method
	c.wheel();//calling abstract method
	c.display1();//calling final method
	vehicle.brake();//calling static method
	
}
 void wheel () {System.out.println("car have four wheel");}
}