package aajakoworkshop;
public class Calculator {
    
    public int add(int a, int b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public double add(double a, double b, double c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        
        int result1 = calculator.add(5, 8);
        System.out.println("Sum of 5 and 8 (int): " + result1);
        
        int result2 = calculator.add(10, 15, 20);
        System.out.println("Sum of 10, 15, and 20 (int): " + result2);
        
        double result3 = calculator.add(3.5, 2.7);
        System.out.println("Sum of 3.5 and 2.7 (double): " + result3);
        
        double result4 = calculator.add(1.1, 2.2, 3.3);
        System.out.println("Sum of 1.1, 2.2, and 3.3 (double): " + result4);
    }
}
