package aajakorevision;

public class Triangle {
    double base, height;
    int x = 10;
    int y = 20;
    int add = x + y; 

    // Default constructor
    Triangle() {
        System.out.println("Default constructor value: " + add); // Moved inside constructor
    }

    // Parameterized constructor
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    // Method to calculate area
    void area() {
        double area = 0.5 * base * height;
        System.out.println("Area: " + area);
    }

    public static void main(String[] args) {
//        Triangle t1 = new Triangle(); // Calls the default constructor
        Triangle t2 = new Triangle(20, 30); // Calls the parameterized constructor
        t2.area(); // Calls the area method
    }
}
