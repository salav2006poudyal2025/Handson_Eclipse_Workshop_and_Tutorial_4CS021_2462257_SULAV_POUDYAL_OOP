package march4;

import java.util.Scanner;

public class Radius {
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in); 
	        
	        System.out.print("Enter the radius: ");
	        double radius= sc.nextDouble();
	        
	        double area = Math.PI * Math.pow(radius, 2);
	        
    System.out.println("The area of the circle is: " + area);

    sc.close();
}
}