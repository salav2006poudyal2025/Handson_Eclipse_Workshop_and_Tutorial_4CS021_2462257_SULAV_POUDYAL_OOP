package aajakotutorial;

import java.util.Scanner;

public class Qno4 {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Enter gar data (M/F): ");
	        char gender = scanner.next().charAt(0);
	        
	        gender = Character.toUpperCase(gender);
	        
	        switch (gender) {
	            case 'M':
	                System.out.println("Gender: kata ho");
	                
	                break;
	            case 'F':
	                System.out.println("Gender: kt ho");
	                break;
	                
	            default:
	                System.out.println("Invalid input vayo!!! Please enter M or F.");
	        }
	        
	        scanner.close();
	    }
}
