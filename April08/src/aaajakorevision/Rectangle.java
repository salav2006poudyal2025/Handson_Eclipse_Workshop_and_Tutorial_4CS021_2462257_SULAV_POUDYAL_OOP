package aaajakorevision;

class Shape {
    void CalculateArea() {} 
    void CalculatePerimeter() {}
}

public class Rectangle extends Shape {
    double length, breadth;

    void CalculateArea() {
        double areaR = length * breadth;
        System.out.println("Area: " + areaR);
    }

    void CalculatePerimeter() {
        double perimeterR = 2 * (length + breadth);
        System.out.println("Perimeter: " + perimeterR);
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.length = 5.0;   
        r.breadth = 3.0;  

        r.CalculateArea();
        r.CalculatePerimeter();
    }
}
