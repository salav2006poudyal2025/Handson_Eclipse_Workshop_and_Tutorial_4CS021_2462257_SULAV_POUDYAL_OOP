package GharMaGarniRe;
class Shape {
 public double getPerimeter() {
     return 0.0;
 }

 public double getArea() {
     return 0.0;
 }
}

public class Circle extends Shape {
	double radius;

 public Circle(double radius) {
     this.radius = radius;
 }

 @Override
 public double getPerimeter() {
     return 2 * Math.PI * radius;
 }
 @Override
 public double getArea() {
     return Math.PI * radius * radius;
 }


 public static void main(String[] args) {
     Circle myCircle = new Circle(5.0);

     System.out.println("Circle with radius 5:");
     System.out.printf("Perimeter: %.2f\n", myCircle.getPerimeter());
     System.out.printf("Area: %.2f\n", myCircle.getArea());
 }
}
