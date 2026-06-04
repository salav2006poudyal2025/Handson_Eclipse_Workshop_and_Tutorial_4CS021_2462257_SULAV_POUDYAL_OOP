package aaajakorevision;

abstract class Vehicle {
    abstract int maxSpeed();
    Vehicle() {System.out.println("Vehicle Created");}
}

class Bike extends Vehicle {
    int maxSpeed() {return 150;}
    Bike() {System.out.println("Bike Created");}}

public class Car extends Vehicle {
    int maxSpeed() {return 120; }
    Car() {System.out.println("Car Created");}
    
public static void main(String[] args) {
        Car c = new Car();
        System.out.println("Car Max Speed: " + c.maxSpeed() + " km/h");

        Bike b = new Bike();
        System.out.println("Bike Max Speed: " + b.maxSpeed() + " km/h");
    }
}
