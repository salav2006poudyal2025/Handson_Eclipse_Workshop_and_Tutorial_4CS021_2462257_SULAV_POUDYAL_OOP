//5.	Create an abstract class named Vehicle which consist of two methods: wheel and door. Both the methods have void return type and no parameters. 
//      The method wheel has no implementation.
//6.	Create a class name Bus and extend the Vehicle class.
package aajakowhorkshops;

abstract class Vehicle {
	    abstract void wheel();

	    void door() {
	        System.out.println("A vehicle has doors.");
	    }
	}

	class Bus extends Vehicle {
	    @Override
	    void wheel() {
	        System.out.println("A bus has 6 wheels.");
	    }

	    @Override
	    void door() {
	        System.out.println("A bus has 2 doors.");
	    }

public static void main(String[] args) {
	        Bus bus = new Bus();
	        bus.wheel();
	        bus.door();
	    }
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	