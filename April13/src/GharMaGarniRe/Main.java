package GharMaGarniRe;
public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota Supra", 45000.0, 75.5);

        System.out.println("Model: " + car.getModel());
        System.out.println("Price: $" + car.getPrice());
        System.out.println("Fuel Level: " + car.getFuelLevel() + "%");

        car.setModel("Nissan GTR");
        car.setPrice(60000.0);

        System.out.println("\nAfter updates:");
        System.out.println("Model: " + car.getModel());
        System.out.println("Price: $" + car.getPrice());

        System.out.println("Fuel Level (unchanged): " + car.getFuelLevel() + "%");
    }
}
