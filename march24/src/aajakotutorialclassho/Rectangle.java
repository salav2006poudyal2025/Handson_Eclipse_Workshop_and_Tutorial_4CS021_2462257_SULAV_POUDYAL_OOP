//super() keyword:
//11.	Implement a class Shape with attributes color and method area().
//12.	Create a subclass Rectangle that inherits from Shape and adds attributes length and width.
//13.	Use super() to initialize the color attribute in the Rectangle constructor.

package aajakotutorialclassho;
 class Shape{//parent class
	 String color; //attributes
	 public void display() {System.out.println("color:"+color);}
	 Shape(String colors){this.color=colors;}} //constructor
 

public class Rectangle extends Shape { //child class
	double length, width; //attributes

	Rectangle(String colors, double length, double width) {
		super(colors);this.length=length;this.width=width;}
	
public void area() {
	double area=length*width;
	super.display(); //inovking immediate parentsclass method
	System.out.println("area of rectangke:"+area);
//	System.out.println(su[per.color);
}
	
	public static void main(String[] args) {
		Rectangle r =  new Rectangle ("white", 20,10);
		r.area();//child class method callling 
		
	} 
}
