//Arrays:1. Develop a Java program that declares and initializes an array of integers. Print the elements of the array in reverse order.
package aaajakoworkshop;

public class Qno1 {

	public static void main(String[] args) {
		 int[] numbers = {1, 2, 3, 4, 5};
	        
	        System.out.println("Array in reverse order:");
	        for (int i = numbers.length - 1; i >= 0; i--) {
	            System.out.print(numbers[i] + " ");
	        }
	    }
	}