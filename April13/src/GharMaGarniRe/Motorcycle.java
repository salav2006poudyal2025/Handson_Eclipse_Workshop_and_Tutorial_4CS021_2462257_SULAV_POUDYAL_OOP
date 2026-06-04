package GharMaGarniRe;

abstract class Vehicle {
	public abstract void startEngine();
	 public abstract void stopEngine();
}

class Cars extends Vehicle {
 @Override
 public void startEngine() {
     System.out.println("Car engine starting");
 }
 
 @Override
 public void stopEngine() {
     System.out.println("Car engine stopping");
 }
}

public class Motorcycle extends Vehicle {
 @Override
 public void startEngine() {
     System.out.println("Motorcycle engine starting");
 }
 
 @Override
 public void stopEngine() {
     System.out.println("Motorcycle engine stopping");
 }

public static void main(String[] args) {
     Vehicle myCar = new Cars();
     Vehicle myBike = new Motorcycle();
     
     System.out.println("Starting vehicles:");
     myCar.startEngine();
     myBike.startEngine();
     
     System.out.println("\nStopping vehicles:");
     myCar.stopEngine();
     myBike.stopEngine();
 }
}