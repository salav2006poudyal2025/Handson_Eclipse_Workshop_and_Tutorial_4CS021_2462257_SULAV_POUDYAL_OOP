package march4;

import java.util.Scanner;

public class Milestokm {
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the distance in miles: ");
	        double miles = sc.nextDouble();

	        double kilometers = miles * 1.60934;

	        System.out.println(miles + " miles is equal to " + kilometers + " kilometers.");

	        sc.close();
	    }
}
