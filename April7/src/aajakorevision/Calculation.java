package aajakorevision;

public class Calculation {
	//instance method
	double mul(double a, double b) {
		return a*b;
}
	
	//static method
	static int add(int a, int b) {
		return a+b;
}
	
public static void main(String[] args) {
	Calculation c = new Calculation();
	
	//instance method calling
	System.out.println("multiplication"+c.mul(10, 10));
	
	//static method calling
	System.out.println(add(20, 30));
	}
}
