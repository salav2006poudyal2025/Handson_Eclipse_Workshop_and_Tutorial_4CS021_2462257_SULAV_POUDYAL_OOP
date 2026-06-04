package aajakoworkshop;

import java.util.Scanner;

public class Qno4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();        

        if (age >= 1 && age < 18) {
            System.out.println("It is a young.");
        } else {
            System.out.println("It is a old.");
        }
        
        scanner.close();
}
}