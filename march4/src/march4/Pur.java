package march4;

import java.util.Scanner;

public class Pur {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the quantity of items: ");
	        int quantity = sc.nextInt();

	     
	        System.out.print("Enter the price per item: ");
	        double pricePerItem = sc.nextDouble();

	        double totalCost = quantity * pricePerItem;

	        System.out.println("The total cost is: " + totalCost);

	        sc.close();
	    }
	}

