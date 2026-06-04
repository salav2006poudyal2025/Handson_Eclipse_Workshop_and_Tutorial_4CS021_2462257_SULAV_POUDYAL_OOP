package march4;

import java.util.Scanner;

public class Squares {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter the length of a square:");
        double length = scan.nextDouble(); 
        
        double areaS = Math.pow(length, 2); 
        System.out.println("Area of the square: " + areaS);
        
        
        scan.close(); 
    }
}
