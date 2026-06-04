package aajakoworkshop;

import java.util.Scanner;

public class Qno5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("medical condition xa kei nai ? (Y/N): ");
        char input = scanner.next().charAt(0);
   
        if (input == 'y' || input == 'N') {
            System.out.println("you can't sit in exam.");
        } else {
            System.out.println("you can sit in exam.");
            
	        scanner.close();

        }
    }
}