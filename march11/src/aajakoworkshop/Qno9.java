package aajakoworkshop;

import java.util.Scanner;

public class Qno9 {


	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Enter the value of n: ");
	        int n = scanner.nextInt();

	        int sum = 0;
	        int number = 2;
	        
	        int count = 0;
	        
	        while (count < n) {
	            sum += number;
	            number += 2; 
	            count++;
	        }

	        System.out.println("The sum of the first " + n + " even numbers is: " + sum);
	        
	        scanner.close();
	    }
	}
