package aajakoworkshop;

import java.util.Scanner;

public class Qno8 {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter marks for Physics: ");
	        double physics = scanner.nextDouble();
	        
	        System.out.print("Enter marks for Chemistry: ");
	        double chemistry = scanner.nextDouble();
	        
	        System.out.print("Enter marks for Biology: ");
	        double biology = scanner.nextDouble();
	        
	        System.out.print("Enter marks for Mathematics: ");
	        double math = scanner.nextDouble();
	        
	        System.out.print("Enter marks for Computer: ");
	        double computer = scanner.nextDouble();

	        double total = physics + chemistry + biology + math + computer;
	        double percentage = (total / 500) * 100;

	        char grade;
	        if (percentage >= 90) {
	            grade = 'A';
	        } else if (percentage >= 80) {
	            grade = 'B';
	        } else if (percentage >= 70) {
	            grade = 'C';
	        } else if (percentage >= 60) {
	            grade = 'D';
	        } else if (percentage >= 40) {
	            grade = 'E';
	        } else{
	            grade = 'F';
	        }

	        System.out.println("\nTotal Marks: " + total + " / 500");
	        
	        System.out.println("Percentage: " + percentage + "%");
	        
	        System.out.println("Grade: " + grade);
	        
	        scanner.close();
	    }
	}

