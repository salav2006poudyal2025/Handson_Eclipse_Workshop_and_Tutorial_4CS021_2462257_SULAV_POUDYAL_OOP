//Use the add method to add two integers (e.g., 5 and 8) and display the result.
//Call the add method with three integers (e.g., 10, 15, and 20) and display the result.
//Use the add method to add two doubles (e.g., 3.5 and 2.7) and display the result.
//Call the add method with three doubles (e.g., 1.1, 2.2, and 3.3) and display the result.
package aaajakorevision;
public class Calculator {
    
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(double a, double b, double c) {
        return a + b + c;
    }

public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Adding two integers: " + c.add(5, 8)); 
        System.out.println("Adding three integers: " + c.add(10, 15, 20));
        System.out.println("Adding two doubles: " + c.add(3.5, 2.7));
        System.out.println("Adding three doubles: " + c.add(1.1, 2.2, 3.3));
    }
}
