package aajakotutorial;

import java.util.Scanner;

public class Qno5 {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Enter a month number (1-12): ");
	        int month = scanner.nextInt();
	        
	        String monthName;

	        switch (month) {
	        
	            case 1:  monthName = "Jan"; 
	            break;
	            case 2:  monthName = "Feb"; 
	            break;
	            case 3:  monthName = "Mar"; 
	            break;
	            case 4:  monthName = "Apr"; 
	            break;
	            case 5:  monthName = "May"; 
	            break;
	            case 6:  monthName = "Jun"; 
	            break;
	            case 7:  monthName = "Jul"; 
	            break;
	            case 8:  monthName = "Aug"; 
	            break;
	            case 9:  monthName = "Sep"; 
	            break;
	            case 10: monthName = "Oct"; 
	            break;
	            case 11: monthName = "Nov"; 
	            break;
	            case 12: monthName = "Dec"; 
	            break;
	            
	            default: monthName = "Invalid month number vayo !!!! Please enter a number between 1 and 12.";
	        }

	        System.out.println("The corresponding month is: " + monthName);
	        
	        scanner.close();

	    }
	}

