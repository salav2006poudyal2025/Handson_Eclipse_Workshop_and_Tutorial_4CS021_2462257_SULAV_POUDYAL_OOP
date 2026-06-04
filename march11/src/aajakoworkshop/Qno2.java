//Write a program to print the multiplication table of a number using user input.
package aajakoworkshop;

import java.util.Scanner;

public class Qno2 {
	 public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	            System.out.print("Enter a number: ");
	            int num = scanner.nextInt();

	            System.out.println("Multiplication table of " + num + ":");
	            
	            for (int i = 1; i <= 10; i++) {
	                System.out.println(num + " x " + i + " = " + (num * i));
	            }

	            scanner.close();
	        }
	    }