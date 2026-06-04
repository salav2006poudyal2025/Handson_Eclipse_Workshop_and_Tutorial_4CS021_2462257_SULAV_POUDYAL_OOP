package GharMaGarniRe;
public class Car {
    private String model;
    private double price;
    private double fuelLevel;

    public Car(String model, double price, double fuelLevel) {
        this.model = model;
        this.price = price;
        this.fuelLevel = fuelLevel;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }
}
