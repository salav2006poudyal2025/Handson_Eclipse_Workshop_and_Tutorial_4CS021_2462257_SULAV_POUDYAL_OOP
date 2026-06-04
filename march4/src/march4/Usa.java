package march4;

import java.util.Scanner;

public class Usa {
	    public static void main(String[] args) {     
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the amount in U.S. dollars: ");
	        double amountInUSD = sc.nextDouble();

	        System.out.print("Enter the exchange rate (USD to target currency): ");
	        double exchangeRate = sc.nextDouble(); 

	        double convertedAmount = amountInUSD * exchangeRate;

	        System.out.println("The converted amount is: " + convertedAmount);

	        sc.close();
	    }
	}


