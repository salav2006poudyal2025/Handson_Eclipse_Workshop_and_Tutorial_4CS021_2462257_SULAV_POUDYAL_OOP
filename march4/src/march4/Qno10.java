package march4;

import java.util.Scanner;

public class Qno10 {
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.print("Enter the length: ");
	        double num1 = sc.nextDouble();

	        System.out.print("Enter the width: ");
	        double num2 = sc.nextDouble();
	        
	        double perimeter = 2 * (num1 + num2);

	        System.out.println("perimeter of rectangle: " + perimeter);
	      
	        sc.close(); 
	    }
	}
