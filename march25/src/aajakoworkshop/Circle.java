package aajakoworkshop;

class Shape {
    void getArea() {}
    void getPerimeter() {}
}

public class Circle extends Shape {
    double radius;

    Circle(double radius) {this.radius = radius;}

    void getArea() {
        double areaC = Math.PI * Math.pow(radius, 2);
        System.out.println("Area: " + areaC);
    }

    void getPerimeter() {
        double perimeterC = 2 * Math.PI * radius;
        System.out.println("Perimeter: " + perimeterC);
    }


    public static void main(String[] args) {
        Circle circle = new Circle(10);
        circle.getArea();
        circle.getPerimeter();

        Shape shape = new Circle(20);
        shape.getArea();
        shape.getPerimeter();
    }
}
