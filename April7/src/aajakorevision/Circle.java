package aajakorevision;

public class Circle {
	double radius;

	void area() {
		double area=Math.PI*Math.pow(radius, 2);
		System.out.println("area:"+area);
	}
	
	void perimeter() {
		double perimeter=2*Math.PI*radius;
		System.out.println("perimeter:"+perimeter);
	}
	
public static void main(String[] args) {
	Circle c = new Circle ();
	c.radius=20.5;
	c.area();
	c.perimeter();
	
	}
}
