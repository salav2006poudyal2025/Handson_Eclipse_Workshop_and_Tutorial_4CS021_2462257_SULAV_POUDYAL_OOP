//Abstraction
//1.	Create an abstract class Shape
//2.	The Shape class has two abstract methods: calculateArea() and calculatePerimeter. Both the methods have a return type of void
//3. 	create a class Quadrilateral which extends the abstract class Shape.
//4.	Implement all the abstract method of the parent class

package aajakowhorkshops;

abstract class Shape {
    abstract void calculateArea();
    abstract void calculatePerimeter();
}

public class Quadrilateral extends Shape {
    double length, breadth;

    Quadrilateral(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Area: " + area);
    }

    @Override
    void calculatePerimeter() {
        double perimeter = 2 * (length + breadth);
        System.out.println("Perimeter: " + perimeter);
    }

public static void main(String[] args) {
        Quadrilateral quad = new Quadrilateral(5, 10);
        quad.calculateArea();
        quad.calculatePerimeter();
    }
}
