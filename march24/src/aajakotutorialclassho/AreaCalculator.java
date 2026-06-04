//Method Overloading:
//16.	Create a class AreaCalculator with method calculateArea and perform the following tasks:
//a.	Create an overloaded method named calculateArea to compute and display the area of a rectangle using length and width.
//b.	Overload the calculateArea method to calculate and display the area of a square using the side length.
//c.	Overload the calculateArea method again to calculate and display the area of a triangle using base and height.

package aajakotutorialclassho;

public class AreaCalculator {

    public void calculateArea(double length, double width) {
        double areaR = length * width;
        System.out.println("Area of rectangle: " + areaR);
    }

    public void calculateArea(double length) {
        double areaS = length * length;
        System.out.println("Area of square: " + areaS);
    }

    public void calculateArea(int height, int breadth) {
        double areaT = 0.5 * height * breadth;
        System.out.println("Area of triangle: " + areaT);
    }

    public static void main(String[] args) {
        AreaCalculator aC = new AreaCalculator();
        aC.calculateArea(20, 10); // Rectangle
        aC.calculateArea(30);     // Square
        aC.calculateArea(5, 5);   // Triangle
    }
}
