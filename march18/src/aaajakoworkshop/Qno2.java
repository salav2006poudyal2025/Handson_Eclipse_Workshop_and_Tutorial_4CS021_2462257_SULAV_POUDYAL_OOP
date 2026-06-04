//arrays
//Implement a Java program that finds the sum and average of elements in an array of floating-point numbers.
package aaajakoworkshop;

public class Qno2 {

	public static void main(String[] args) {
		 double[] numbers = {1.2, 2.3, 3.4};
	        
	        double sum = 0;
	        
	        for (double num : numbers) {
	            sum += num;
	        }
	        
	        double average = sum / numbers.length;
	        
	        System.out.println("Sum: " + sum);
	        System.out.println("Average: " + average);
	    }
	}