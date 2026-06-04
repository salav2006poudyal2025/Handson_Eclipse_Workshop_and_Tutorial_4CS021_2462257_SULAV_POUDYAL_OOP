package aaajakotutorial;

abstract class Shape {
 abstract double getRectangleArea(double length, double breadth);
 abstract double getSquareArea(double side);
 abstract double getCircleArea(double radius);
}

class Area extends Shape {
	
 @Override
 double getRectangleArea(double length, double breadth) {
     return length * breadth;
 }

 @Override
 double getSquareArea(double side) {
     return side * side;
 }

 @Override
 double getCircleArea(double radius) {
     return Math.PI * radius * radius;
 }
}

public class ShapeTest {
 public static void main(String[] args) {
     Area area = new Area();

     System.out.println("Rectangle Area: " + area.getRectangleArea(5, 10));
     System.out.println("Square Area: " + area.getSquareArea(4));
     System.out.println("Circle Area: " + area.getCircleArea(7));
 }
}

